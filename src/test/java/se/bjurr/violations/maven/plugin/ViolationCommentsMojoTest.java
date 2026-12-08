package se.bjurr.violations.maven.plugin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.File;
import java.net.URI;
import java.util.Arrays;
import org.apache.maven.plugin.MojoExecutionException;
import org.junit.jupiter.api.Test;
import se.bjurr.violations.git.ViolationsReporterDetailLevel;
import se.bjurr.violations.lib.reports.Parser;

public class ViolationCommentsMojoTest {

  public String getTestResources() throws Exception {
    URI uri = ViolationCommentsMojoTest.class.getResource("/spotbugsXml.xml").toURI();
    return new File(uri).getParentFile().getAbsolutePath();
  }

  @Test
  public void testThatItIsCountingCorrectly() throws Exception {
    ViolationCommentsMojo sut = new ViolationCommentsMojo();
    sut.setMaxViolations(99999);

    setupViolationPatterns(sut);

    sut.setPrintViolations(true);
    RecordingLog recordingLog = new RecordingLog();
    sut.setLog(recordingLog);

    sut.setDetailLevel(ViolationsReporterDetailLevel.VERBOSE);

    sut.execute();

    assertThat(recordingLog.getInfo())
        .contains(
            "Summary\n"
                + "|            |      |      |       |       |\n"
                + "| Reporter   | INFO | WARN | ERROR | Total |\n"
                + "|            |      |      |       |       |\n"
                + "+------------+------+------+-------+-------+\n"
                + "|            |      |      |       |       |\n"
                + "| Checkstyle | 0    | 5    | 0     | 5     |\n"
                + "|            |      |      |       |       |\n"
                + "+------------+------+------+-------+-------+\n"
                + "|            |      |      |       |       |\n"
                + "| PMD        | 0    | 1    | 0     | 1     |\n"
                + "|            |      |      |       |       |\n"
                + "+------------+------+------+-------+-------+\n"
                + "|            |      |      |       |       |\n"
                + "| Spotbugs   | 1    | 0    | 0     | 1     |\n"
                + "|            |      |      |       |       |\n"
                + "+------------+------+------+-------+-------+\n"
                + "|            |      |      |       |       |\n"
                + "|            | 1    | 6    | 0     | 7     |\n"
                + "|            |      |      |       |       |\n"
                + "+------------+------+------+-------+-------+");
  }

  @Test
  public void testThatNothingIsPrintedWhenThereAreNoViolations() throws Exception {
    ViolationCommentsMojo sut = new ViolationCommentsMojo();
    sut.setMaxViolations(99999);

    ViolationConfig vc = new ViolationConfig();
    vc.setFolder(getTestResources());
    vc.setParser(Parser.CHECKSTYLE);
    vc.setPattern(".*/nonexistent-report\\.xml");
    vc.setReporter("Checkstyle");
    sut.setViolations(Arrays.asList(vc));

    sut.setPrintViolations(true);
    RecordingLog recordingLog = new RecordingLog();
    sut.setLog(recordingLog);

    sut.execute();

    assertThat(recordingLog.getInfo().toString()).doesNotContain("Violations in repo");
  }

  @Test
  public void testThatMissingFolderIsSkipped() throws Exception {
    ViolationCommentsMojo sut = new ViolationCommentsMojo();
    sut.setMaxViolations(0);

    ViolationConfig vc = new ViolationConfig();
    String missingFolder = new File(getTestResources(), "does-not-exist").getAbsolutePath();
    vc.setFolder(missingFolder);
    vc.setParser(Parser.FINDBUGS);
    vc.setPattern(".*spotbugsXml\\.xml$");
    vc.setReporter("Spotbugs");
    sut.setViolations(Arrays.asList(vc));

    RecordingLog recordingLog = new RecordingLog();
    sut.setLog(recordingLog);

    sut.execute();

    assertThat(recordingLog.getInfo().toString())
        .contains("Folder " + missingFolder + " not found, skipping Spotbugs (FINDBUGS)");
  }

  @Test
  public void testThatItFails() throws Exception {
    ViolationCommentsMojo sut = new ViolationCommentsMojo();
    sut.setMaxViolations(0);
    setupViolationPatterns(sut);

    RecordingLog recordingLog = new RecordingLog();
    sut.setLog(recordingLog);

    assertThatThrownBy(sut::execute)
        .isInstanceOf(MojoExecutionException.class)
        .hasMessageContaining("Too many violations found, max is 0 but found 7");
  }

  @Test
  public void testThatItCanBeSkipped() throws Exception {
    ViolationCommentsMojo sut = new ViolationCommentsMojo();
    sut.setMaxViolations(0);
    setupViolationPatterns(sut);
    sut.setSkip(true);

    RecordingLog recordingLog = new RecordingLog();
    sut.setLog(recordingLog);

    sut.execute();

    assertThat(recordingLog.getInfo().toString()).contains("Skipping violations");
  }

  private void setupViolationPatterns(ViolationCommentsMojo sut) throws Exception {
    ViolationConfig vc1 = new ViolationConfig();
    vc1.setFolder(getTestResources());
    vc1.setParser(Parser.CHECKSTYLE);
    vc1.setPattern(".*/checkstyle-result\\.xml");
    vc1.setReporter("Checkstyle");

    ViolationConfig vc2 = new ViolationConfig();
    vc2.setFolder(getTestResources());
    vc2.setParser(Parser.PMD);
    vc2.setPattern(".*/pmd\\.xml");
    vc2.setReporter("PMD");

    ViolationConfig vc3 = new ViolationConfig();
    vc3.setFolder(getTestResources());
    vc3.setParser(Parser.FINDBUGS);
    vc3.setPattern(".*/spotbugsXml\\.xml");
    vc3.setReporter("Spotbugs");

    sut.setViolations(Arrays.asList(vc1, vc2, vc3));
  }
}

## 3.5.1 (2026-12-08)

### Bug Fixes

-  skip violation config when folder does not exist (#28) (#32) ([bfadf](https://github.com/tomasbjerre/violations-maven-plugin/commit/bfadfb5a7ba5ad9) Tomas Bjerre)  

### Dependency updates

- update dependency se.bjurr.violations:violations-maven-plugin to v3.5.0 (#31) ([176db](https://github.com/tomasbjerre/violations-maven-plugin/commit/176db424c6e69e6) renovate[bot])  
- update dependency se.bjurr.maven:bjurr-maven-plugin-parent to v1.4.0 (#30) ([a72d4](https://github.com/tomasbjerre/violations-maven-plugin/commit/a72d441e5bb2491) renovate[bot])  
- update dependency se.bjurr.violations:violations-git-lib-transitives to v2.7.5 (#29) ([31d17](https://github.com/tomasbjerre/violations-maven-plugin/commit/31d1750d7d9d3a5) renovate[bot])  
## 3.5.0 (2026-12-03)

### Features

-  add skip property (violations.skip) ([baab4](https://github.com/tomasbjerre/violations-maven-plugin/commit/baab40a41bf2419) Claude)  

### Bug Fixes

-  add scm connection required by git-scm-maven-plugin ([8a94a](https://github.com/tomasbjerre/violations-maven-plugin/commit/8a94a788a6681b8) Claude)  

### Dependency updates

- update dependency se.bjurr.maven:bjurr-maven-plugin-parent to v1.3.0 ([70cf7](https://github.com/tomasbjerre/violations-maven-plugin/commit/70cf78986d46ee4) renovate[bot])  
### Other changes

**Merge pull request #27 from tomasbjerre/renovate/se.bjurr.maven-bjurr-maven-plugin-parent-1.x**

* chore(deps): update dependency se.bjurr.maven:bjurr-maven-plugin-parent to v1.3.0 

[a924a](https://github.com/tomasbjerre/violations-maven-plugin/commit/a924a870039917f) Tomas Bjerre *2026-12-03 12:45:11*


## 3.4.2 (2026-11-02)

### Bug Fixes

-  bump bjurr-maven-plugin-parent to 1.2.4 ([5ca8d](https://github.com/tomasbjerre/violations-maven-plugin/commit/5ca8dd8d1469ed2) Tomas Bjerre)  

## 3.4.0 (2026-09-18)

### Features

-  add sarifFile and diffSarifFile options (#14) ([24c02](https://github.com/tomasbjerre/violations-maven-plugin/commit/24c022749bd67bb) Tomas Bjerre)  
-  add diffCodeClimateFile and diffViolationsFile options (#13) ([b9a97](https://github.com/tomasbjerre/violations-maven-plugin/commit/b9a97b646cdc1fa) Tomas Bjerre)  

### Bug Fixes

-  skip printing the report when there are zero violations ([88355](https://github.com/tomasbjerre/violations-maven-plugin/commit/883557f4f3eb342) Tomas Bjerre)  

### Dependency updates

- update dependency se.bjurr.violations:violations-git-lib-transitives to v2.7.1 (#18) ([5b644](https://github.com/tomasbjerre/violations-maven-plugin/commit/5b6448c22427188) renovate[bot])  
- update dependency se.bjurr.violations:violations-maven-plugin to v3.3.0 (#17) ([c71a7](https://github.com/tomasbjerre/violations-maven-plugin/commit/c71a7f7e8645e0c) renovate[bot])  
- update dependency se.bjurr.maven:bjurr-maven-plugin-parent to v1.2.2 (#16) ([d6974](https://github.com/tomasbjerre/violations-maven-plugin/commit/d6974670604a426) renovate[bot])  
- update dependency org.apache.maven.plugins:maven-plugin-plugin to v3.16.0 (#15) ([8b188](https://github.com/tomasbjerre/violations-maven-plugin/commit/8b188ff9bfc4a75) renovate[bot])  
- update dependency maven-wrapper to v3.3.4 (#12) ([f1da8](https://github.com/tomasbjerre/violations-maven-plugin/commit/f1da8fd7a31f12c) renovate[bot])  
- update dependency maven to v3.9.16 (#11) ([77b7b](https://github.com/tomasbjerre/violations-maven-plugin/commit/77b7bcac58c09db) renovate[bot])  
### Other changes

**Merge pull request #10 from tomasbjerre/feature/skip-empty-violations-output**

* fix: skip printing the report when there are zero violations 

[9c5c7](https://github.com/tomasbjerre/violations-maven-plugin/commit/9c5c7b4752af9ac) Tomas Bjerre *2026-09-16 17:48:47*

**Superseded by centralized publish-draft-releases.yaml in .github**


[d62d6](https://github.com/tomasbjerre/violations-maven-plugin/commit/d62d69e865173fc) Tomas Bjerre *2026-09-14 19:58:59*

**Auto-publish pending draft releases weekly**


[80da4](https://github.com/tomasbjerre/violations-maven-plugin/commit/80da47c305ada4f) Tomas Bjerre *2026-09-14 19:47:54*

**Remove accidentally-recreated override; this repo has real CI and should inherit full automerge from the account default**


[007de](https://github.com/tomasbjerre/violations-maven-plugin/commit/007deca7f9f8df1) Tomas Bjerre *2026-09-14 19:36:49*


## 3.3.0 (2026-09-14)

### Features

-  **ci**  add draft/publish release workflow ([044d2](https://github.com/tomasbjerre/violations-maven-plugin/commit/044d2b3a5fe2774) Tomas Bjerre)  

### Dependency updates

- se.bjurr.violations:violations-lib:2.1.0 -> 2.2.0 ([c22e9](https://github.com/tomasbjerre/violations-maven-plugin/commit/c22e9db3b70044b) Tomas Bjerre)  
- migrate from JUnit 4 to JUnit 6 ([a3666](https://github.com/tomasbjerre/violations-maven-plugin/commit/a3666d92b8d7281) Tomas Bjerre)  
### Other changes

**Add 10-day minimumReleaseAge to reduce supply-chain risk from very-fresh releases**


[4d246](https://github.com/tomasbjerre/violations-maven-plugin/commit/4d246154d26ec50) Tomas Bjerre *2026-09-14 18:48:04*

**Real CI now exists, allow automerge again**


[47f85](https://github.com/tomasbjerre/violations-maven-plugin/commit/47f8525faa7ffce) Tomas Bjerre *2026-09-14 18:22:48*

**Add PR CI via shared bundle-maven-ci workflow**


[e9a5b](https://github.com/tomasbjerre/violations-maven-plugin/commit/e9a5bd8e2a93c55) Tomas Bjerre *2026-09-14 18:22:45*

**No CI in this repo, never automerge dependency PRs here**


[4d943](https://github.com/tomasbjerre/violations-maven-plugin/commit/4d943a18a9c994c) Tomas Bjerre *2026-09-14 18:02:36*

**[maven-release-plugin] prepare for next development iteration**


[51809](https://github.com/tomasbjerre/violations-maven-plugin/commit/5180936da4d8f74) Tomas Bjerre *2026-09-13 18:31:22*


# violations-maven-plugin changelog

Changelog of violations-maven-plugin.

## 3.2.1 (2026-09-13)

### Bug Fixes

-  resolve spotbugs violations in ViolationCommentsMojo ([0d799](https://github.com/tomasbjerre/violations-maven-plugin/commit/0d799d5e26d8e33) Tomas Bjerre)  

### Dependency updates

- update dependencies ([ab578](https://github.com/tomasbjerre/violations-maven-plugin/commit/ab57864e0ea65be) Tomas Bjerre)  
- update junit, assertj-core and maven-plugin-plugin ([ee50a](https://github.com/tomasbjerre/violations-maven-plugin/commit/ee50a861b5eba73) Tomas Bjerre)  
### Other changes

**Fix broken Maven Central badge in README**

* maven-badges.herokuapp.com is down; switch to img.shields.io badge 
* linking to search.maven.org. 
* Co-Authored-By: Claude Sonnet 5 &lt;noreply@anthropic.com&gt; 
* Claude-Session: https://claude.ai/code/session_011PGVf85V1VhJj4oM3rKh7b 

[79aa3](https://github.com/tomasbjerre/violations-maven-plugin/commit/79aa3577454eb19) Tomas Bjerre *2026-09-13 08:52:01*


## 3.2.0 (2026-09-13)

### Features

-  replacing gson with jackson ([4f592](https://github.com/tomasbjerre/violations-maven-plugin/commit/4f5920ebbdf988f) Tomas Bjerre)  

## 3.1.2 (2025-10-23)

### Bug Fixes

-  marking it as thread safe ([763e5](https://github.com/tomasbjerre/violations-maven-plugin/commit/763e5b706d8e05f) Tomas Bjerre)  

## 3.1.1 (2025-10-05)

### Bug Fixes

-  docfx message_severity ([ff679](https://github.com/tomasbjerre/violations-maven-plugin/commit/ff679c0164991b4) Tomas Bjerre)  

## 3.1.0 (2025-09-28)

### Features

-  PMDCPD 7 ([d495d](https://github.com/tomasbjerre/violations-maven-plugin/commit/d495d2ec628e587) Tomas Bjerre)  

### Dependency updates

- parent ([5e162](https://github.com/tomasbjerre/violations-maven-plugin/commit/5e162b911dfa9ba) Tomas Bjerre)  
## 3.0.0 (2025-09-19)

### Breaking changes

-  using violations-git-lib with transitives, easier vulnerability scans ([a7f6f](https://github.com/tomasbjerre/violations-maven-plugin/commit/a7f6f3ef2c05ed9) Tomas Bjerre)  

## 2.2.9 (2025-08-12)

### Dependency updates

- jgit:7.3.0.202506031305-r ([2ec37](https://github.com/tomasbjerre/violations-maven-plugin/commit/2ec37bef1ccfcc3) Tomas Bjerre)  
## 2.2.8 (2025-07-28)

### Dependency updates

- dependencies ([1c9cf](https://github.com/tomasbjerre/violations-maven-plugin/commit/1c9cf746b6c6dc4) Tomas Bjerre)  
## refs/tags/2.2.7 (2025-07-14)

## 2.2.7 (2025-07-14)

## 2.2.6 (2025-07-14)

## 2.2.5 (2025-07-14)

## 2.2.4 (2025-07-14)

## 2.2.3 (2025-07-14)

### Dependency updates

- violations-git-lib:2.3.2 -> 2.3.6 ([2eb5b](https://github.com/tomasbjerre/violations-maven-plugin/commit/2eb5b1031bfbf8d) Tomas Bjerre)  
## 2.2.2 (2025-05-10)

### Bug Fixes

-  setting version in pom ([fab82](https://github.com/tomasbjerre/violations-maven-plugin/commit/fab823cbdb90104) Tomas Bjerre)  

### Dependency updates

- dependencies ([19b6e](https://github.com/tomasbjerre/violations-maven-plugin/commit/19b6e7fc706ae80) Tomas Bjerre)  
## 2.2.0 (2024-10-05)

### Features

-  stepping dependencies and using Java 11 ([8f23d](https://github.com/tomasbjerre/violations-maven-plugin/commit/8f23d4715639885) Tomas Bjerre)  

## 2.1.0 (2024-03-24)

### Features

-  coverity parser ([e09ce](https://github.com/tomasbjerre/violations-maven-plugin/commit/e09ce6e81509625) Tomas Bjerre)  

## 2.0.0 (2024-01-27)

### Breaking changes

-  JGit 6 and Java 11 ([5654e](https://github.com/tomasbjerre/violations-maven-plugin/commit/5654eecb4ea237a) Tomas Bjerre)  

## 1.50.9 (2023-09-17)

### Bug Fixes

-  avoiding duplicated fingerprints in CodeClimate report ([ae4fd](https://github.com/tomasbjerre/violations-maven-plugin/commit/ae4fdecbde7b761) Tomas Bjerre)  
-  allow MSBuild in Program Files (x86) and support NU1701 ([bb263](https://github.com/tomasbjerre/violations-maven-plugin/commit/bb263282e38c442) Tomas Bjerre)  

## 1.50.8 (2023-06-01)

### Bug Fixes

-  massive speed regression when processing lots of files ([d6a6f](https://github.com/tomasbjerre/violations-maven-plugin/commit/d6a6f0b54f11724) Tomas Bjerre)  

## 1.50.7 (2023-03-16)

### Bug Fixes

-  rule resolution in sarif ([0dd3c](https://github.com/tomasbjerre/violations-maven-plugin/commit/0dd3c6dba79f3e0) Tomas Bjerre)  

## 1.50.6 (2023-02-26)

### Bug Fixes

-  create directories of json report ([1d81b](https://github.com/tomasbjerre/violations-maven-plugin/commit/1d81bd144343ac2) Tomas Bjerre)  

## 1.50.5 (2023-01-15)

### Bug Fixes

-  relative paths to root in sarif/codeclimate export ([ffe34](https://github.com/tomasbjerre/violations-maven-plugin/commit/ffe34980e1009ce) Tomas Bjerre)  

### Other changes


## 1.50.4 (2022-09-25)

### Bug Fixes

-  change defaultPhase to validate ([e9b60](https://github.com/tomasbjerre/violations-maven-plugin/commit/e9b603a873b2a3d) Tomas Bjerre)  [#2](https://github.com/tomasbjerre/violations-maven-plugin/issues/2)  

## 1.50.3 (2022-09-24)

### Bug Fixes

-  relative in CodeClimate ([da0f2](https://github.com/tomasbjerre/violations-maven-plugin/commit/da0f21453f95d2f) Tomas Bjerre)  

## 1.50.2 (2022-09-24)

### Bug Fixes

-  make paths relative in CodeClimate ([adaf6](https://github.com/tomasbjerre/violations-maven-plugin/commit/adaf6190b14f506) Tomas Bjerre)  [#3](https://github.com/tomasbjerre/violations-maven-plugin/issues/3)  

### Other changes


## refs/tags/1.50.0 (2022-09-01)

## refs/tags/1.0.0 (2022-09-01)

## 0.1.0 (2022-09-01)

### Features

-  stepping violations-lib ([f1cf0](https://github.com/tomasbjerre/violations-maven-plugin/commit/f1cf0b1bad459c9) Tomas Bjerre)  

## 1.49 (2022-03-27)

### Features

-  stepping lib versions ([442c8](https://github.com/tomasbjerre/violations-maven-plugin/commit/442c8180196c6ac) Tomas Bjerre)  

## 1.48 (2021-08-05)

## 1.45 (2021-08-05)

## 1.44 (2021-08-05)

### Other changes

**jacoco**


[c638f](https://github.com/tomasbjerre/violations-maven-plugin/commit/c638fd758f1dfc6) Tomas Bjerre *2021-08-05 12:58:40*


## 1.43 (2021-03-29)

### Other changes

**interpreting Fatal in AndroidLint as Error**


[5d06f](https://github.com/tomasbjerre/violations-maven-plugin/commit/5d06fb1964f3dcc) Tomas Bjerre *2021-03-29 15:00:49*


## 1.42 (2020-10-04)

### Other changes

**check_name and engine_name in CodeClimate**


[8da45](https://github.com/tomasbjerre/violations-maven-plugin/commit/8da452a6fb20bd2) Tomas Bjerre *2020-10-04 10:29:29*


## 1.41 (2020-10-04)

### Other changes

**check_name and engine_name in CodeClimate #112**


[b401b](https://github.com/tomasbjerre/violations-maven-plugin/commit/b401bdf3571005f) Tomas Bjerre *2020-10-04 07:26:05*


## 1.40 (2020-09-27)

### Other changes

**Find Security Bugs messages**


[9b645](https://github.com/tomasbjerre/violations-maven-plugin/commit/9b64534ea3fef09) Tomas Bjerre *2020-09-27 16:23:02*


## 1.39 (2020-09-23)

### Other changes

**Allow Checkstyle reports with no line**


[83c25](https://github.com/tomasbjerre/violations-maven-plugin/commit/83c251909058de0) Tomas Bjerre *2020-09-23 16:42:15*


## 1.38 (2020-09-20)

### Other changes

**violations-lib 1.128**


[408b1](https://github.com/tomasbjerre/violations-maven-plugin/commit/408b1668d252483) Tomas Bjerre *2020-09-20 13:15:36*


## 1.37 (2020-07-05)

### Other changes


## 1.36 (2020-03-29)

### Other changes

**Not including lines in codeclimate fingerprint tomasbjerre/violations-maven-plugin#1**


[5e000](https://github.com/tomasbjerre/violations-maven-plugin/commit/5e00063d1173141) Tomas Bjerre *2020-03-29 14:15:47*


## 1.35 (2020-02-03)

### Other changes

**CPPCheckParser with auto closed <error/> tags tomasbjerre/violations-lib#82**


[ebada](https://github.com/tomasbjerre/violations-maven-plugin/commit/ebada783958d640) Tomas Bjerre *2020-02-03 16:59:18*


## 1.34 (2020-01-19)

### Other changes

**Filtering out duplicated violations**


[ef8a3](https://github.com/tomasbjerre/violations-maven-plugin/commit/ef8a3ed7a4bfac1) Tomas Bjerre *2020-01-19 15:59:46*

**Test**


[32ea7](https://github.com/tomasbjerre/violations-maven-plugin/commit/32ea7c183928ac6) Tomas Bjerre *2020-01-19 13:42:10*


## 1.33 (2020-01-19)

### Other changes

**Adding tostring to enable debugging**


[75f79](https://github.com/tomasbjerre/violations-maven-plugin/commit/75f7924515586ba) Tomas Bjerre *2020-01-19 09:28:03*


## 1.31 (2020-01-03)

### Other changes

**Add support for sonar issue report formats >= v7.5 tomasbjerre/violations-lib#80**


[28c87](https://github.com/tomasbjerre/violations-maven-plugin/commit/28c8760179eba96) Tomas Bjerre *2020-01-03 07:02:38*


## 1.30 (2019-10-22)

### Other changes

**Protolint tomasbjerre/violations-lib#79**


[bb06c](https://github.com/tomasbjerre/violations-maven-plugin/commit/bb06cf327315c5b) Tomas Bjerre *2019-10-22 03:41:07*


## 1.29 (2019-10-10)

### Other changes

**Corrections in Pydocstyle**


[a55d3](https://github.com/tomasbjerre/violations-maven-plugin/commit/a55d3ee248f24fe) Tomas Bjerre *2019-10-10 16:00:58*


## 1.28 (2019-10-09)

### Other changes

**maxMessageColumnWidth = 30**


[0d3cd](https://github.com/tomasbjerre/violations-maven-plugin/commit/0d3cdf9fc5d7f0a) Tomas Bjerre *2019-10-09 16:31:21*


## 1.27 (2019-10-08)

### Other changes

**Using column widths as min 0 and max given**


[b02e9](https://github.com/tomasbjerre/violations-maven-plugin/commit/b02e99b14d22a2a) Tomas Bjerre *2019-10-08 17:56:38*


## 1.26 (2019-10-06)

### Other changes

**Less logging on info level**

* &quot;No references specified&quot; 

[8f0b2](https://github.com/tomasbjerre/violations-maven-plugin/commit/8f0b25e241105e6) Tomas Bjerre *2019-10-06 16:12:07*


## 1.25 (2019-10-05)

### Other changes

**By default dont print violations in diff**


[287f4](https://github.com/tomasbjerre/violations-maven-plugin/commit/287f4089a772cd4) Tomas Bjerre *2019-10-05 08:34:32*


## 1.24 (2019-10-05)

### Other changes

**More logging**


[75036](https://github.com/tomasbjerre/violations-maven-plugin/commit/7503664c1a1f2b8) Tomas Bjerre *2019-10-05 06:28:33*


## 1.23 (2019-10-04)

### Other changes

**Always front slashes when searching FS**


[58c46](https://github.com/tomasbjerre/violations-maven-plugin/commit/58c465065bb1de3) Tomas Bjerre *2019-10-04 14:55:33*


## 1.22 (2019-10-03)

### Other changes

**Using ASCII chars in tables**


[ac0af](https://github.com/tomasbjerre/violations-maven-plugin/commit/ac0afd8a3df7607) Tomas Bjerre *2019-10-03 18:11:18*

**Create FUNDING.yml**


[3eb25](https://github.com/tomasbjerre/violations-maven-plugin/commit/3eb258914c396b3) Tomas Bjerre *2019-09-28 06:59:04*


## 1.21 (2019-09-07)

### Other changes

**CodeClimate export**


[2586d](https://github.com/tomasbjerre/violations-maven-plugin/commit/2586dc5416db8f4) Tomas Bjerre *2019-09-07 15:02:34*


## 1.20 (2019-08-03)

### Other changes

**Changing name of JSHINT parser to JSLINT**


[5b22b](https://github.com/tomasbjerre/violations-maven-plugin/commit/5b22b4bebfa5e05) Tomas Bjerre *2019-08-03 12:18:48*

**doc**


[f5db2](https://github.com/tomasbjerre/violations-maven-plugin/commit/f5db2c1e48047c9) Tomas Bjerre *2019-06-13 14:40:04*

**JDK11**


[48209](https://github.com/tomasbjerre/violations-maven-plugin/commit/482095efd08c991) Tomas Bjerre *2019-06-12 19:45:41*


## 1.19 (2019-03-30)

### Other changes

**Correcting Sonar severity**


[a0b2a](https://github.com/tomasbjerre/violations-maven-plugin/commit/a0b2a88f789fb65) Tomas Bjerre *2019-03-30 19:55:13*


## 1.18 (2019-03-23)

### Other changes

**Sonar Report**


[aa5d8](https://github.com/tomasbjerre/violations-maven-plugin/commit/aa5d8599981cfc3) Tomas Bjerre *2019-03-23 14:57:13*


## 1.17 (2019-03-13)

### Other changes

**Klocwork line numbers**


[db58f](https://github.com/tomasbjerre/violations-maven-plugin/commit/db58fc3d7e76149) Tomas Bjerre *2019-03-13 19:06:44*


## 1.16 (2019-03-07)

### Other changes

**golangci-lint**


[71d4a](https://github.com/tomasbjerre/violations-maven-plugin/commit/71d4a322aaebd74) Tomas Bjerre *2019-03-07 15:32:06*


## 1.15 (2019-01-14)

### Other changes

**Avoiding faulty slash with CodeNarc**


[d7da3](https://github.com/tomasbjerre/violations-maven-plugin/commit/d7da30295296a94) Tomas Bjerre *2019-01-14 17:18:52*


## 1.14 (2019-01-09)

### Other changes

**Making CodeNarc respect source directory**


[777f0](https://github.com/tomasbjerre/violations-maven-plugin/commit/777f0de32fbd0e5) Tomas Bjerre *2019-01-09 18:53:18*

**Automatically stepping dependencies**


[9f2be](https://github.com/tomasbjerre/violations-maven-plugin/commit/9f2be1e30a29f52) Tomas Bjerre *2018-09-23 19:21:23*

**Automating reporters in readme**


[9e7b6](https://github.com/tomasbjerre/violations-maven-plugin/commit/9e7b6689276994a) Tomas Bjerre *2018-09-23 12:44:13*

**Doc**


[12557](https://github.com/tomasbjerre/violations-maven-plugin/commit/125576bd214a6d6) Tomas Bjerre *2018-09-22 18:26:09*

**Documenting parsers as a table**


[c49bf](https://github.com/tomasbjerre/violations-maven-plugin/commit/c49bfeddee59814) Tomas Bjerre *2018-09-22 08:41:21*


## 1.13 (2018-09-20)

### Other changes

**Correcting Kotlin parsers**


[14c68](https://github.com/tomasbjerre/violations-maven-plugin/commit/14c68befd72502b) Tomas Bjerre *2018-09-20 23:47:03*


## 1.12 (2018-09-20)

### Other changes

**Kotlin Maven and Gradle parsers**


[9c427](https://github.com/tomasbjerre/violations-maven-plugin/commit/9c427c7f94f02a7) Tomas Bjerre *2018-09-20 14:02:09*


## 1.11 (2018-09-17)

### Other changes

**Fix optional rule in YAMLLint**


[90716](https://github.com/tomasbjerre/violations-maven-plugin/commit/90716dd89046459) Tomas Bjerre *2018-09-17 13:18:46*


## 1.10 (2018-09-15)

### Other changes

**YAMLLint**


[8f541](https://github.com/tomasbjerre/violations-maven-plugin/commit/8f541d81ab36ff8) Tomas Bjerre *2018-09-15 07:47:44*


## 1.9 (2018-09-12)

### Other changes

**Removing Fliptables dependency**


[01744](https://github.com/tomasbjerre/violations-maven-plugin/commit/01744d7eaee5b74) Tomas Bjerre *2018-09-12 20:35:25*

**Updating readme with parsers**


[f2578](https://github.com/tomasbjerre/violations-maven-plugin/commit/f257850280bf8e9) Tomas Bjerre *2018-09-12 17:04:41*

**NullAway**


[5ee14](https://github.com/tomasbjerre/violations-maven-plugin/commit/5ee1411d3effd1c) Tomas Bjerre *2018-04-14 05:51:36*


## 1.8 (2018-02-13)

### Other changes

**PCLint**


[a9dcf](https://github.com/tomasbjerre/violations-maven-plugin/commit/a9dcfb711271b21) Tomas Bjerre *2018-02-13 18:40:45*


## 1.7 (2018-01-14)

### Other changes

**Google error-prone**


[b622a](https://github.com/tomasbjerre/violations-maven-plugin/commit/b622a43454ea975) Tomas Bjerre *2018-01-14 11:30:57*

**Doc**


[150cc](https://github.com/tomasbjerre/violations-maven-plugin/commit/150ccb01d9fa614) Tomas Bjerre *2018-01-14 07:12:02*


## 1.6 (2018-01-13)

### Other changes

**Parameterize max width of reporter table**


[f9382](https://github.com/tomasbjerre/violations-maven-plugin/commit/f9382bf0c16fec8) Tomas Bjerre *2018-01-13 19:38:39*


## 1.5 (2017-12-31)

### Other changes

**Un-escape XML when reading attributes**


[fa268](https://github.com/tomasbjerre/violations-maven-plugin/commit/fa2682c71497278) Tomas Bjerre *2017-12-31 06:08:07*

**Relocating to correct Java identifier**


[9a907](https://github.com/tomasbjerre/violations-maven-plugin/commit/9a90734ec0e9235) Tomas Bjerre *2017-12-30 18:51:13*


## 1.4 (2017-12-30)

### Other changes

**Check violations in diff**


[68c21](https://github.com/tomasbjerre/violations-maven-plugin/commit/68c21c4e120db8f) Tomas Bjerre *2017-12-30 15:17:47*

**Doc**


[86ccb](https://github.com/tomasbjerre/violations-maven-plugin/commit/86ccb3f1b8a5c1d) Tomas Bjerre *2017-12-26 19:21:58*


## 1.3 (2017-12-25)

### Other changes

**Limiting width**


[8e742](https://github.com/tomasbjerre/violations-maven-plugin/commit/8e7428f8bf184ef) Tomas Bjerre *2017-12-25 19:23:31*

**Doc**


[cbc97](https://github.com/tomasbjerre/violations-maven-plugin/commit/cbc97a242c7b58b) Tomas Bjerre *2017-12-25 06:57:15*


## 1.2 (2017-12-25)

### Other changes

**Doc**


[9a0f8](https://github.com/tomasbjerre/violations-maven-plugin/commit/9a0f8f38eb621d7) Tomas Bjerre *2017-12-25 06:55:07*


## 1.1 (2017-12-24)

### Other changes

**Removing final from attributes**


[4d30b](https://github.com/tomasbjerre/violations-maven-plugin/commit/4d30b3ea01788db) Tomas Bjerre *2017-12-24 17:24:06*

**Doc**


[010a3](https://github.com/tomasbjerre/violations-maven-plugin/commit/010a3f936a03a3e) Tomas Bjerre *2017-12-24 16:09:01*


## 1.0 (2017-12-24)

### Other changes

**Initial**


[fc250](https://github.com/tomasbjerre/violations-maven-plugin/commit/fc250914fecc042) Tomas Bjerre *2017-12-24 16:02:07*



import sbt.*

object AppDependencies {

  private lazy val hmrcBootstrapPlayVersion = "10.10.0"
  private lazy val hmrcMongoPlayVersion     = "2.15.0"
  private lazy val logbackVersion           = "1.6.8"

  private val compile = Seq(
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30" % hmrcBootstrapPlayVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"        % hmrcMongoPlayVersion,
    "uk.gov.hmrc"       %% "tax-year"                  % "6.0.0",
    "uk.gov.hmrc"       %% "agent-mtd-identifiers"     % "3.0.0"
  )

  private val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30"  % hmrcBootstrapPlayVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30" % hmrcMongoPlayVersion
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test

}

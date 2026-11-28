lazy val commonRef = RootProject(file("../common"))

lazy val root = project
  .in(file("."))
  .dependsOn(commonRef)
  .settings(
    libraryDependencies ++= Seq(
      "com.malliina" %% "primitives" % "6.18.0",
      "commons-codec" % "commons-codec" % "1.23.0"
    ),
    Seq(
      "com.github.sbt" % "sbt-release" % "1.6.0",
      "com.github.sbt" % "sbt-pgp" % "2.4.0",
      "org.scalameta" % "sbt-mdoc" % "2.10.0",
      "org.scalameta" % "sbt-scalafmt" % "2.6.2"
    ) map addSbtPlugin
  )

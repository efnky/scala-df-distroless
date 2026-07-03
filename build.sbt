ThisBuild / scalaVersion := "2.13.16"
ThisBuild / version      := "0.1.0"

lazy val root = (project in file("."))
  .settings(
    name := "scala-df-distroless",
    assembly / mainClass       := Some("Main"),
    assembly / assemblyJarName := "app.jar"
  )

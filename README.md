# scala-df-distroless

Bölüm 4 — Dockerfile base / libc / port (Kaniko, birincil yol).

Multi-stage: sbt assembly fat-jar → runtime `gcr.io/distroless/java21-debian12` (glibc,
trusted, minimal). `EXPOSE 8080`. Beklenen ✅: glibc trusted → inject uygulanabilir, EXPOSE
8080 → doğru routing, pod sağlıklı.

- Dil/Framework: Scala 2.13.16 / sbt-assembly (fat-jar)
- Bağımlılık: scala-library (JDK HttpServer)
- Mimari: Monolit
- Build path: Kaniko + sağlanan Dockerfile
- Port: 8080 (EXPOSE)

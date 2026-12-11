ARG baseImageVersion
FROM eventuateio/eventuate-examples-docker-images-quarkus-example-base-image:$baseImageVersion
COPY build/quarkus-app/quarkus-run.jar service.jar
COPY build/quarkus-app/lib/ lib/
COPY build/quarkus-app/app/ app/
COPY build/quarkus-app/quarkus/ quarkus/

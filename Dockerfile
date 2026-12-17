FROM alpine:3.25.0

RUN apk add \
  openjdk21-jdk gradle nushell \
  --repository=http://dl-cdn.alpinelinux.org/alpine/edge/community

WORKDIR /app

CMD ["nu"]

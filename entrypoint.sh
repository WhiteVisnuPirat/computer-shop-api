#!/bin/sh

echo "Waiting for database to be ready..."

while ! nc -z postgres 5432; do
  sleep 1
done

echo "Database is ready!"

exec java \
  -XX:+UseZGC \
  -XX:+ZGenerational \
  -XX:+UseStringDeduplication \
  -XX:+HeapDumpOnOutOfMemoryError \
  -XX:HeapDumpPath=/app/heapdump.hprof \
  -Djava.security.egd=file:/dev/./urandom \
  -jar app.jar
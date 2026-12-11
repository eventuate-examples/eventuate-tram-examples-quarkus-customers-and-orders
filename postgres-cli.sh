#! /bin/bash -e

docker run "$@" \
   --name postgresterm --network=eventuate-teqco_default \
   --rm postgres:18 \
   sh -c 'export PGPASSWORD=eventuate; exec psql -h postgres -U eventuate'

docker compose down

docker rm bc-mtr-station

cd bc-mtr-station

./mvnw clean install -DskipTests

docker build -t bc-mtr-station:0.0.1 -f Dockerfile .

cd ..

docker compose up -d
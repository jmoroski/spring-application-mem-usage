

build:
	mvn clean install
	docker build -f baseline/Dockerfile -t baseline:latest baseline
	docker build -f baseline/Dockerfile.layered -t baseline-layered:latest baseline
	docker build -f baseline-no-starters/Dockerfile -t baseline-no-starters:latest baseline-no-starters
	docker build -f baseline-no-starters/Dockerfile.layered -t baseline-no-starters-layered:latest baseline-no-starters

run:
	docker compose up -d

stop:
	docker compose down
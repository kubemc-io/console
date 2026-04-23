.PHONY: help install hooks-install dev dev-frontend dev-backend \
        build build-frontend build-backend \
        test test-frontend test-backend \
        lint lint-frontend lint-backend \
        clean

help:
	@echo "Targets:"
	@echo "  install         Install pnpm deps and git hooks"
	@echo "  hooks-install   (Re)install Lefthook-managed git hooks"
	@echo "  dev-frontend    Run Nuxt dev server (http://localhost:3000)"
	@echo "  dev-backend     Run Quarkus dev mode (http://localhost:8080)"
	@echo "  build           Build both sides"
	@echo "  test            Run both test suites"
	@echo "  lint            Run both lint/format gates"
	@echo "  clean           Remove build artifacts"

install:
	pnpm install
	$(MAKE) hooks-install

hooks-install:
	git config --unset-all core.hooksPath || true
	./frontend/node_modules/.bin/lefthook install

dev-frontend:
	pnpm -C frontend dev

dev-backend:
	cd backend && ./mvnw quarkus:dev

build: build-frontend build-backend

build-frontend:
	pnpm -C frontend build

build-backend:
	cd backend && ./mvnw -q package

test: test-frontend test-backend

test-frontend:
	pnpm -C frontend test

test-backend:
	cd backend && ./mvnw -q test

lint: lint-frontend lint-backend

lint-frontend:
	pnpm -C frontend lint

lint-backend:
	cd backend && ./mvnw -q formatter:validate impsort:check enforcer:enforce

clean:
	rm -rf frontend/.nuxt frontend/.output frontend/node_modules/.cache
	cd backend && ./mvnw -q clean

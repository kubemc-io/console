# KubeMC

## About project

KubeMC the project which is set as a target to manage minecraft servers easily into kubernetes cluster.
And making minecraft k8s-native.

## Stack

- Java
- Quarkus
- GraphQL

## Standards

- DDD

## Naming

for the code here is the naming convention:
world/domain/
world/application/
world/presentation/model/
world/presentation/resolver/

server/domain/
server/application/
server/presentation/model/
server/presentation/resolver/

presentation/model/ holds schema-type DTOs + Edge + Connection classes.
presentation/resolver/ holds @GraphQLApi Query/Mutation resolvers.

for graphql mutations: objectAction
for graphql queries: object, objects

## Dev Tooling

See `.claude/TOOLING.md` for the formatter, import sorter, compile gate,
architecture tests, and pre-commit hook. Run `./mvnw initialize` once
after cloning to install the hook.



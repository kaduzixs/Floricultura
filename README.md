# 4centao

Projeto Spring Boot da floricultura 4centao.

## Executar
1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK 21 (ou uma versão compatível com o Spring Boot configurado no projeto).
3. Defina as variáveis de ambiente `DB_USERNAME` e `DB_PASSWORD` com as credenciais do PostgreSQL/Supabase.
4. Execute `floricultura._centao.Application`.
5. Acesse `http://localhost:8080`.

A configuração do Spring está em `src/main/resources/application.yaml`. As propriedades `application`, `datasource` e `jpa` ficam dentro de `spring`.

A página inicial está em `src/main/resources/static/index.html`.

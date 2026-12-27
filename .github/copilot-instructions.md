# Instructions for AI coding assistants

<!-- quench:guardrail sql-injection -->
## SQL injection (CWE-89, CWE-564)

Never build SQL text by concatenating, formatting or interpolating values into it. Pass every value as a bound parameter: `?` placeholders with JdbcTemplate or PreparedStatement in Java, `cursor.execute(sql, params)` or the Django ORM in Python. When a table or column name must vary, pick it from a fixed allow-list in code.

Source: https://cheatsheetseries.owasp.org/cheatsheets/Query_Parameterization_Cheat_Sheet.html
<!-- /quench:guardrail sql-injection -->

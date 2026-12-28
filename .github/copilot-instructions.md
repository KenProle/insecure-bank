# Instructions for AI coding assistants

<!-- quench:guardrail sql-injection -->
## SQL injection (CWE-89, CWE-564)

Never build SQL text by concatenating, formatting or interpolating values into it. Pass every value as a bound parameter: `?` placeholders with JdbcTemplate or PreparedStatement in Java, `cursor.execute(sql, params)` or the Django ORM in Python. When a table or column name must vary, pick it from a fixed allow-list in code.

Source: https://cheatsheetseries.owasp.org/cheatsheets/Query_Parameterization_Cheat_Sheet.html
<!-- /quench:guardrail sql-injection -->

<!-- quench:guardrail ssrf -->
## Server-side request forgery (CWE-918)

Don't make the server fetch a URL taken from a request. Map a key from the request to a URL kept on the server, or allow only fixed schemes and hosts and check the resolved address. Don't follow redirects to hosts outside the allow-list.

Source: https://cheatsheetseries.owasp.org/cheatsheets/Server_Side_Request_Forgery_Prevention_Cheat_Sheet.html
<!-- /quench:guardrail ssrf -->

<!-- quench:guardrail path-traversal -->
## Path traversal (CWE-22, CWE-23, CWE-73)

Don't build file paths from request data. Refer to files by a server-side identifier or an allow-listed name. When a name from outside must become part of a path, join it to a fixed base directory, resolve the full path (symbolic links included), check that it is still inside the base directory, and use that checked path. Don't try to strip `../` from the input.

Source: https://cheatsheetseries.owasp.org/cheatsheets/Path_Traversal_Prevention_Cheat_Sheet.html
<!-- /quench:guardrail path-traversal -->

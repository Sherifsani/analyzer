# Analyzer

Small Spring Boot service that analyzes strings and provides filtering and natural-language filtering.

## Quick start

Requirements:

- Java 21
- Maven

Run locally:

```bash
./mvnw spring-boot:run
```

Or build and run:

```bash
mvn -DskipTests=true package
java -jar target/analyzer-0.0.1-SNAPSHOT.jar
```

The service runs by default on `http://localhost:8080`.

## Endpoints

1. Create / analyze a string

POST /strings

Request body (JSON):

```json
{ "value": "some string to analyze" }
```

Success: 201 Created with analyzed details.

2. Get an analyzed string

GET /strings/{input}

Returns analyzed details for the exact input value (or null if not present).

3. Filter with explicit query params

GET /

Query parameters supported (both snake_case and camelCase are accepted):

- is_palindrome / isPalindrome (Boolean)
- min_length / minLength (Integer)
- max_length / maxLength (Integer)
- word_count / wordCount (Integer)
- contains_character / containsCharacter (String)

Success: 200 OK with body:

```json
{
  "data": [
    /* array of analyzed objects */
  ],
  "count": 3,
  "filtersApplied": {
    /* filters */
  },
  "interpretedQuery": {
    /* only present when using natural-language endpoint */
  }
}
```

4. Natural language filtering

GET /strings/filter-by-natural-language?query=...

Example queries supported:

- "all single word palindromic strings" → word_count=1, is_palindrome=true
- "strings longer than 10 characters" → min_length=11
- "palindromic strings that contain the first vowel" → is_palindrome=true, contains_character=a
- "strings containing the letter z" → contains_character=z

Success: 200 OK with same data shape and `interpretedQuery` field added.

Errors:

- 400 Bad Request : Unable to parse natural language query
- 422 Unprocessable Entity : Query parsed but resulted in conflicting filters

5. Delete a string

DELETE /strings/{string_value}

Success: 204 No Content
Error: 404 Not Found if string not present

## Notes on natural-language parsing

The `NaturalLanguageParser` utility uses simple heuristics to map common English phrases into filters. It is intentionally lightweight and rule-based.

Known limitations:

- Only handles basic phrases (palindromic, single word, longer than N, containing the letter X, "first vowel" heuristic -> 'a').
- Number parsing is simple and may not handle words-for-numbers ("ten") reliably.
- Does not support complex boolean combinations or nested logic.

If you need more robust NLP parsing, I recommend integrating a library or service specialized for natural-language understanding.

## Tests

Run unit tests:

```bash
mvn test
```

Or run a single test class:

```bash
mvn -Dtest=AnalyzerServiceFilterTests test
```




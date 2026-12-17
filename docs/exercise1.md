# Exercise 1 — Dataset and targets

Branch `feature/exercise-1-dataset`

Work in `TargetGenerator.java`, `TargetGeneratorTest.java`, and this guide.

Implement `generate(data, count, seed)`. Use a seeded random generator and
return exactly `count` targets. Start with the values at indices `0`,
`data.length / 2`, and `data.length - 1` when there are at least three slots.
Include at least one absent value if there are four or more slots. Use the
remaining slots for reproducibly chosen hits and misses. Repeated target values
are allowed. Check misses against the actual input, which can contain any
signed integer. Preserve the dataset and document the mix you choose.

Enable the starter tests and run `mvn -Dtest=TargetGeneratorTest test`.
Document the target selection method and include passing test output in the
pull request.

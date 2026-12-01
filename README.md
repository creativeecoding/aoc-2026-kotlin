# Advent of Code 2026 - Kotlin

My solutions for [Advent of Code 2026](https://adventofcode.com/2026) in Kotlin.

| Day | Problem | Solution |
| --- | --- | --- |
| 01 | [Dusty Shed](https://adventofcode.com/2026/day/1) | [Day01.kt](src/Day01.kt) |

## Notes

### Day 1 - Dusty Shed
All the numbers in the input are under 1000, so instead of sorting the list I just used a frequency array (`IntArray(1000)`) to count how many times each ID appears.

- **Part 1:** Loop through the frequency array 3 times to find the max value, multiply its index into the result, and set that position to `0` so it doesn't get picked again.
- **Part 2:** Same idea, just looking for the smallest non-zero count (`f[i] != 0`) instead of the max. Used `Long` for the product since the result gets pretty big.

Time complexity is `O(n)` because we only read the input once and the array size is fixed at 1000. Space complexity is `O(1)`.

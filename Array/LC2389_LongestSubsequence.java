// LeetCode 2389 - Longest Subsequence With Limited Sum
// Difficulty: Easy
// For each query, find the maximum number of elements in a subsequence
// whose sum does not exceed that query.
// Example: nums = [4,5,2,1], queries = [3,10,21]
// Expected: [2,3,4]
// Edge cases to test: query below the smallest element, query equal to
// a prefix sum, and query large enough to include every element.

class LC2389_LongestSubsequence {
    public int[] answerQueries(int[] nums, int[] queries) {
        // Approach: Sort the array in ascending order, then use prefix sum.
        // For each query, use binary search to find how many elements fit.
        // Target complexity: O(n log n + q log n) time, where q is the query count.
        // TODO: Implement the solution.
        throw new UnsupportedOperationException("Not implemented yet");
    }
}

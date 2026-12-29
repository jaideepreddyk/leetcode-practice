# LeetCode Practice

My solutions to LeetCode problems and a few classic algorithms, in Java and Python, grouped by topic. Some problems have several versions, from first attempt to faster solution.

| Topic | Files |
| --- | --- |
| [Arrays and strings](#arrays-and-strings) | 14 |
| [Backtracking](#backtracking) | 8 |
| [Binary search](#binary-search) | 4 |
| [Dynamic programming](#dynamic-programming) | 2 |
| [Greedy](#greedy) | 1 |
| [Heaps](#heaps) | 4 |
| [Linked lists](#linked-lists) | 5 |
| [Sliding window](#sliding-window) | 2 |
| [Sorting](#sorting) | 3 |
| [Stacks](#stacks) | 5 |
| [Trees](#trees) | 19 |

## Arrays and strings

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | [container_with_most_water.py](arrays-and-strings/container_with_most_water.py) |  |
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | [3sum.py](arrays-and-strings/3sum.py) |  |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | [RemoveDuplicates.java](arrays-and-strings/RemoveDuplicates.java) | swapping |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | [RemoveDuplicatesSortedArray.java](arrays-and-strings/RemoveDuplicatesSortedArray.java) | overwriting |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | [removeDuplicatesArray.java](arrays-and-strings/removeDuplicatesArray.java) | second attempt |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | [RemoveElement.java](arrays-and-strings/RemoveElement.java) |  |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | [plus_one.py](arrays-and-strings/plus_one.py) |  |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | [stocks_problem.py](arrays-and-strings/stocks_problem.py) |  |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | [majority_element.py](arrays-and-strings/majority_element.py) |  |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | [ContainsDuplicate.java](arrays-and-strings/ContainsDuplicate.java) |  |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | [move_zeroes.py](arrays-and-strings/move_zeroes.py) |  |
| 1496 | [Path Crossing](https://leetcode.com/problems/path-crossing/) | [PathCrossing.java](arrays-and-strings/PathCrossing.java) |  |
| 1758 | [Minimum Changes To Make Alternating Binary String](https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/) | [AlternatingString.java](arrays-and-strings/AlternatingString.java) |  |
| 1929 | [Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/) | [ConcatenationOfArray.java](arrays-and-strings/ConcatenationOfArray.java) |  |

## Backtracking

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | [letter_combinations_phone_number.py](backtracking/letter_combinations_phone_number.py) |  |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | [generate_parentheses.py](backtracking/generate_parentheses.py) | early incorrect attempt |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | [GenerateParentheses.java](backtracking/GenerateParentheses.java) | brute force |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | [GenerateParenthesesOptimal.java](backtracking/GenerateParenthesesOptimal.java) | backtracking |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | [CombinationSum.java](backtracking/CombinationSum.java) |  |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | [Subsets.java](backtracking/Subsets.java) | first attempt |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | [SubsetsBacktrackingFaster.java](backtracking/SubsetsBacktrackingFaster.java) | faster backtracking |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | [SubsetsBactracking.java](backtracking/SubsetsBactracking.java) | backtracking with a tree |

## Binary search

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | [BinarySearch2D.java](binary-search/BinarySearch2D.java) |  |
| 374 | [Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/) | [GuessGame.java](binary-search/GuessGame.java) |  |
| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | [BinarySearch.java](binary-search/BinarySearch.java) |  |
| 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | [KokoEatsBananas.java](binary-search/KokoEatsBananas.java) |  |

## Dynamic programming

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | [climbing_stairs.py](dynamic-programming/climbing_stairs.py) |  |
| 338 | [Counting Bits](https://leetcode.com/problems/counting-bits/) | [count_bits.py](dynamic-programming/count_bits.py) |  |

## Greedy

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 1066 | [Campus Bikes II](https://leetcode.com/problems/campus-bikes-ii/) | [CampusBikes.java](greedy/CampusBikes.java) | greedy attempt |

## Heaps

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | [KthLargestPQ.java](heaps/KthLargestPQ.java) | PriorityQueue |
| 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | [KthLargest.java](heaps/KthLargest.java) | hand-written min heap |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | [KNearestPoint.java](heaps/KNearestPoint.java) | hand-written min heap |
| 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | [LastStoneWeight.java](heaps/LastStoneWeight.java) | hand-written max heap |

## Linked lists

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | [remove_nth_node.py](linked-lists/remove_nth_node.py) |  |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | [linked_list_cycle.py](linked-lists/linked_list_cycle.py) |  |
| 160 | [Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | [intersection_of_linked_lists.py](linked-lists/intersection_of_linked_lists.py) |  |
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | [reverse_linked_list.py](linked-lists/reverse_linked_list.py) |  |
| 234 | [Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) | [palindrome_linked_list.py](linked-lists/palindrome_linked_list.py) |  |

## Sliding window

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 159 | [Longest Substring with At Most Two Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/) | [LongestTwoDistSubstring.java](sliding-window/LongestTwoDistSubstring.java) | hash map |
| 159 | [Longest Substring with At Most Two Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/) | [LongestTwoSubstringOptimal.java](sliding-window/LongestTwoSubstringOptimal.java) | two fixed arrays |

## Sorting

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 1099 | [Two Sum Less Than K](https://leetcode.com/problems/two-sum-less-than-k/) | [TwoSumK.java](sorting/TwoSumK.java) | uses `QuickSort3` |
| – | Heap sort | [HeapSort.java](sorting/HeapSort.java) |  |
| – | Three-way quicksort | [QuickSort3.java](sorting/QuickSort3.java) |  |

## Stacks

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | [StackParenthesis.java](stacks/StackParenthesis.java) | second attempt |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | [validParentheses.java](stacks/validParentheses.java) |  |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | [min_stack.py](stacks/min_stack.py) | linked list |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | [MinStack.java](stacks/MinStack.java) | two stacks |
| 682 | [Baseball Game](https://leetcode.com/problems/baseball-game/) | [BaseballGame.java](stacks/BaseballGame.java) |  |

## Trees

| # | Problem | Solution | Notes |
| --- | --- | --- | --- |
| 94 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | [inorder_traversal.py](trees/inorder_traversal.py) | iterative |
| 94 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | [InorderTraversal.java](trees/InorderTraversal.java) | recursive |
| 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | [symmetric_tree.py](trees/symmetric_tree.py) |  |
| 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | [SymmetricTree.java](trees/SymmetricTree.java) | first attempt |
| 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | [SymmetricTreeFaster.java](trees/SymmetricTreeFaster.java) | level by level |
| 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | [SymmetricTreeOptimal.java](trees/SymmetricTreeOptimal.java) | recursive |
| 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | [BstLevelOrder.java](trees/BstLevelOrder.java) |  |
| 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | [maximum_depth.py](trees/maximum_depth.py) |  |
| 105 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | [ConstructBinaryTree.java](trees/ConstructBinaryTree.java) |  |
| 108 | [Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | [sorted_array_to_bst.py](trees/sorted_array_to_bst.py) |  |
| 112 | [Path Sum](https://leetcode.com/problems/path-sum/) | [PathSum.java](trees/PathSum.java) |  |
| 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | [TreeRightSideView.java](trees/TreeRightSideView.java) |  |
| 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | [invert_binary_tree.py](trees/invert_binary_tree.py) |  |
| 450 | [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | [DeleteNodeBST.java](trees/DeleteNodeBST.java) |  |
| 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | [diameter_of_binary_tree.py](trees/diameter_of_binary_tree.py) |  |
| 617 | [Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) | [merge_binary_trees.py](trees/merge_binary_trees.py) |  |
| 1120 | [Maximum Average Subtree](https://leetcode.com/problems/maximum-average-subtree/) | [MaxAverageSubtree.java](trees/MaxAverageSubtree.java) |  |
| – | Binary tree search and print | [binary_tree_basics.py](trees/binary_tree_basics.py) | Udacity exercise |
| – | Tree map built on a BST | [TreeMap.java](trees/TreeMap.java) |  |

## Running a solution

Files with a `main` method or sample call can be run directly. Many of the Java ones read their input from the terminal.

```bash
cd binary-search
javac BinarySearch.java
java BinarySearch
```

```bash
python3 dynamic-programming/climbing_stairs.py
```

`CombinationSum`, `SubsetsBacktrackingFaster` and `TreeRightSideView` need Java 21 or newer.

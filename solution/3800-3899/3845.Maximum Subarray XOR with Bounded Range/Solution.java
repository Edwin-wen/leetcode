// clang-format off
// ============================================================================
// 3845. 最大子数组异或值 - 方法一：滑动窗口 + 单调队列 + 0-1 Trie
//
// 【题目描述】
// 给你一个非负整数数组 nums 和一个整数 k。
//
// 你需要选择 nums 的一个 子数组，使得该子数组中元素的 最大值 与 最小值 之间的差值不超过 k。这个子数组的 值 定义为子数组中所有元素按位异或（XOR）的结果。
//
// 返回一个整数，表示所选子数组可能获得的 最大值 。
//
// 子数组 是数组中任意连续、非空 的元素序列。
//
// 示例 1：
//
// 输入： nums = [5,4,5,6], k = 2
//
// 输出： 7
//
// 解释：
//
// - 选择子数组 [5, 4, 5, 6]。
//
// - 该子数组中最大值与最小值的差为 6 - 4 = 2 <= k。
//
// - 该子数组的值为 4 XOR 5 XOR 6 = 7。
//
// 示例 2：
//
// 输入： nums = [5,4,5,6], k = 1
//
// 输出： 6
//
// 解释：
//
// - 选择子数组 [5, 4, 5, 6]。
//
// - 该子数组中最大值与最小值的差为 6 - 6 = 0 <= k。
//
// - 该子数组的值为 6。
//
// 提示：
//
// - 1 <= nums.length <= 4 * 10^4
//
// - 0 <= nums[i] < 2^15
//
// - 0 <= k < 2^15
//
// 【算法思路】
// 子数组 nums[l..r] 的异或值等于前缀异或 prefix[r+1] ^ prefix[l]。当固定右端点 right 时，满足 max - min <= k 的合法左端点构成连续区间 [left, right]。
// 使用两个单调双端队列 maxq、minq 实时维护滑动窗口内的最大值与最小值下标：右端点右移时，若窗口极差超过 k，则不断右移 left，并从带引用计数的 0-1 Trie（15 位二进制前缀树）中删除失效的 prefix[left]。随后在 Trie 中贪心优先走相反位查询与 prefix[right+1] 的最大异或值，再将 prefix[right+1] 插入 Trie。
//
// 【图示推演】
// 以 nums = [5, 4, 5, 6], k = 2 为例（prefix = [0, 5, 1, 4, 2]）：
//   初始 Trie 含 prefix[0]=0
//   right=3(x=6): 窗口 [0,3] 极差 6-4=2 <= 2，Trie 含 {0, 5, 1, 4}
//   查询 prefix[4]=2 与 Trie 中最大异或: 2 ^ 5 = 7 (对应子数组 [4, 5, 6])
//   更新全局最大值 ans = 7。
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 M = 2^15，每个前缀异或进出 0-1 Trie 各一次，每次操作 O(15)。
// - 空间复杂度：O(n log M)，0-1 Trie 节点数与单调队列空间。
// ============================================================================
// clang-format on

class Solution {

    // Trie node for storing prefix XOR values in binary form
    class TrieNode {
        TrieNode[] children = new TrieNode[2]; // 0 and 1 branches
        int count = 0; // number of prefix values passing through this node
    }

    TrieNode root = new TrieNode();

    // Insert or remove a prefix XOR value from the trie
    void updateTrie(int value, int delta) {
        TrieNode current = root;
        for (int bit = 14; bit >= 0; bit--) {
            int currentBit = (value >> bit) & 1;
            if (current.children[currentBit] == null) {
                current.children[currentBit] = new TrieNode();
            }
            current = current.children[currentBit];
            current.count += delta;
        }
    }

    // Find maximum XOR of given value with any value currently in the trie
    int getMaxXor(int value) {
        TrieNode current = root;
        int maxXor = 0;

        for (int bit = 14; bit >= 0; bit--) {
            int currentBit = (value >> bit) & 1;
            int oppositeBit = 1 - currentBit;

            // 在 0-1 Trie 中优先走向相反二进制位以最大化异或结果
            if (current.children[oppositeBit] != null && current.children[oppositeBit].count > 0) {
                maxXor |= (1 << bit);
                current = current.children[oppositeBit];
            } else {
                current = current.children[currentBit];
            }
        }

        return maxXor;
    }

    public int maxXor(int[] nums, int limit) {
        int length = nums.length;

        // Prefix XOR array
        int[] prefixXor = new int[length + 1];
        for (int i = 0; i < length; i++) {
            prefixXor[i + 1] = prefixXor[i] ^ nums[i];
        }

        // Monotonic queues to maintain max and min in sliding window
        Deque<Integer> maxDeque = new ArrayDeque<>();
        Deque<Integer> minDeque = new ArrayDeque<>();

        int left = 0;
        int result = 0;

        updateTrie(prefixXor[0], 1);

        for (int right = 0; right < length; right++) {

            // Maintain decreasing deque for maximum
            while (!maxDeque.isEmpty() && nums[maxDeque.peekLast()] <= nums[right]) {
                maxDeque.pollLast();
            }

            // Maintain increasing deque for minimum
            while (!minDeque.isEmpty() && nums[minDeque.peekLast()] >= nums[right]) {
                minDeque.pollLast();
            }

            maxDeque.addLast(right);
            minDeque.addLast(right);

            // Shrink window if max - min exceeds limit
            // 窗口极差超过 limit 时右移 left，并从 Trie 中移除失效前缀
            while (nums[maxDeque.peekFirst()] - nums[minDeque.peekFirst()] > limit) {

                if (maxDeque.peekFirst() == left) {
                    maxDeque.pollFirst();
                }

                if (minDeque.peekFirst() == left) {
                    minDeque.pollFirst();
                }

                updateTrie(prefixXor[left], -1);
                left++;
            }

            // 查询当前右端点对应的最大子数组异或值并插入新前缀
            result = Math.max(result, getMaxXor(prefixXor[right + 1]));
            updateTrie(prefixXor[right + 1], 1);
        }

        return result;
    }
}

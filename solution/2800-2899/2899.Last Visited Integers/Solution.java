// clang-format off
// ============================================================================
// 2899. 上一个遍历的整数 - 方法一：模拟
//
// 【算法思路】
// 用列表 seen 按出现顺序追加正整数（逻辑上等价于倒序插入头部，取第 k 个即取 seen 的倒数第 k 个），用 k 记录当前连续出现的 -1 个数。
// 遍历 nums：若 x == -1，则 k 自增，当 k > seen.length 时向 ans 追加 -1，否则追加 seen 倒数第 k 个元素。
// 若 x 为正整数，则将连续计数 k 重置为 0，并将 x 追加到 seen 末尾。
//
// 【图示推演】
// 示例：nums = [1, 2, -1, -1, -1]
// x=1:  k=0, seen=[1]
// x=2:  k=0, seen=[1, 2]
// x=-1: k=1 <= 2 => 取倒数第 1 个 2, ans=[2]
// x=-1: k=2 <= 2 => 取倒数第 2 个 1, ans=[2, 1]
// x=-1: k=3 > 2  => 追加 -1, ans=[2, 1, -1]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组，每次操作均为 O(1)。
// - 空间复杂度：O(n)，用于存储已见正整数列表 seen。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> lastVisitedIntegers(int[] nums) {
        List<Integer> seen = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int k = 0;
        for (int x : nums) {
            if (x == -1) {
                // 连续 -1 个数超过 seen 长度时添加 -1
                if (++k > seen.size()) {
                    ans.add(-1);
                } else {
                    // 否则添加 seen 的倒数第 k 个元素
                    ans.add(seen.get(seen.size() - k));
                }
            } else {
                // 遇到正整数时重置 k 并加入 seen
                k = 0;
                seen.add(x);
            }
        }
        return ans;
    }
}

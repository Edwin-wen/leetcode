// clang-format off
// ============================================================================
// 1352. 最后 K 个数的乘积 - 方法一：前缀积
// 【算法思路】
// 维护非零段的前缀积数组 s，初始为 [1]，每次 add(num) 且 num != 0 时追加 s[-1] * num。
// 若 num == 0，则包含该 0 的所有后续窗口乘积均为 0，直接将 s 重置为 [1]；查询 getProduct(k) 时若 len(s) <= k 说明末尾 k 个数含 0 返回 0，否则返回 s[-1] / s[-k-1]。
// 【图示推演】
// add(3) -> s=[1, 3]
// add(0) -> 遇 0 重置 s=[1]
// add(2), add(5), add(4) -> s=[1, 2, 10, 40]
// getProduct(2): 40 / 2 = 20; getProduct(4): len(s)=4 <= 4 -> 0
// 【复杂度分析】
// 时间复杂度：add 和 getProduct 均为 O(1)；空间复杂度：O(n)，其中 n 为 add 调用次数。
// ============================================================================
// clang-format on

class ProductOfNumbers {
    private List<Integer> s = new ArrayList<>();

    public ProductOfNumbers() {
        s.add(1);
    }

    public void add(int num) {
        // 遇到 0 时重置前缀积列表
        if (num == 0) {
            s.clear();
            s.add(1);
            return;
        }
        // 追加新的前缀积
        s.add(s.get(s.size() - 1) * num);
    }

    public int getProduct(int k) {
        int n = s.size();
        // 长度不足 k 返回 0，否则通过前缀积相除求区间积
        return n <= k ? 0 : s.get(n - 1) / s.get(n - k - 1);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */
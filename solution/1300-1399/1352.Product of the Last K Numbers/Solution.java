// clang-format off
// ============================================================================
// 1352. 最后 K 个数的乘积 - 方法一：前缀积
// 【题目描述】
// 设计一个算法，该算法接受一个整数流并检索该流中最后 k 个整数的乘积。
//
// 实现 ProductOfNumbers 类：
//
// - ProductOfNumbers() 用一个空的流初始化对象。
//
// - void add(int num) 将数字 num 添加到当前数字列表的最后面。
//
// - int getProduct(int k) 返回当前数字列表中，最后 k 个数字的乘积。你可以假设当前列表中始终 至少 包含 k 个数字。
//
// 题目数据保证：任何时候，任一连续数字序列的乘积都在 32 位整数范围内，不会溢出。
//
// 示例：
//
// 输入：
// ["ProductOfNumbers","add","add","add","add","add","getProduct","getProduct","getProduct","add","getProduct"]
// [[],[3],[0],[2],[5],[4],[2],[3],[4],[8],[2]]
//
// 输出：
// [null,null,null,null,null,null,20,40,0,null,32]
//
// 解释：
// ProductOfNumbers productOfNumbers = new ProductOfNumbers();
// productOfNumbers.add(3); // [3]
// productOfNumbers.add(0); // [3,0]
// productOfNumbers.add(2); // [3,0,2]
// productOfNumbers.add(5); // [3,0,2,5]
// productOfNumbers.add(4); // [3,0,2,5,4]
// productOfNumbers.getProduct(2); // 返回 20 。最后 2 个数字的乘积是 5 * 4 = 20
// productOfNumbers.getProduct(3); // 返回 40 。最后 3 个数字的乘积是 2 * 5 * 4 = 40
// productOfNumbers.getProduct(4); // 返回 0 。最后 4 个数字的乘积是 0 * 2 * 5 * 4 = 0
// productOfNumbers.add(8); // [3,0,2,5,4,8]
// productOfNumbers.getProduct(2); // 返回 32 。最后 2 个数字的乘积是 4 * 8 = 32
//
// 提示：
//
// - 0 <= num <= 100
//
// - 1 <= k <= 4 * 10^4
//
// - add 和 getProduct 最多被调用 4 * 10^4 次。
//
// - 在任何时间点流的乘积都在 32 位整数范围内。
//
// 进阶：您能否 同时 将 GetProduct 和 Add 的实现改为 O(1) 时间复杂度，而不是 O(k) 时间复杂度？
//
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
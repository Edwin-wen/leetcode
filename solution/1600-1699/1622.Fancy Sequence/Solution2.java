// clang-format off
// ============================================================================
// 1622. 奇妙序列 - 方法二：全局仿射变换 + 乘法逆元
// 【题目描述】
// 请你实现三个 API append，addAll 和 multAll 来实现奇妙序列。
//
// 请实现 Fancy 类 ：
//
// - Fancy() 初始化一个空序列对象。
//
// - void append(val) 将整数 val 添加在序列末尾。
//
// - void addAll(inc) 将所有序列中的现有数值都增加 inc 。
//
// - void multAll(m) 将序列中的所有现有数值都乘以整数 m 。
//
// - int getIndex(idx) 得到下标为 idx 处的数值（下标从 0 开始），并将结果对 10^9 + 7 取余。如果下标大于等于序列的长度，请返回 -1 。
//
// 示例：
//
// 输入：
// ["Fancy", "append", "addAll", "append", "multAll", "getIndex", "addAll", "append", "multAll", "getIndex", "getIndex", "getIndex"]
// [[], [2], [3], [7], [2], [0], [3], [10], [2], [0], [1], [2]]
// 输出：
// [null, null, null, null, null, 10, null, null, null, 26, 34, 20]
//
// 解释：
// Fancy fancy = new Fancy();
// fancy.append(2); // 奇妙序列：[2]
// fancy.addAll(3); // 奇妙序列：[2+3] -> [5]
// fancy.append(7); // 奇妙序列：[5, 7]
// fancy.multAll(2); // 奇妙序列：[5*2, 7*2] -> [10, 14]
// fancy.getIndex(0); // 返回 10
// fancy.addAll(3); // 奇妙序列：[10+3, 14+3] -> [13, 17]
// fancy.append(10); // 奇妙序列：[13, 17, 10]
// fancy.multAll(2); // 奇妙序列：[13*2, 17*2, 10*2] -> [26, 34, 20]
// fancy.getIndex(0); // 返回 26
// fancy.getIndex(1); // 返回 34
// fancy.getIndex(2); // 返回 20
//
// 提示：
//
// - 1
//
// - 0
//
// - 总共最多会有 10^5 次对 append，addAll，multAll 和 getIndex 的调用。
//
// 【算法思路】
// 每次 addAll 和 multAll 均作用于当前所有已有元素，因此可以用全局线性变换 f(x) = (a * x + b) % MOD 统一表示后续所有操作，初始 a = 1, b = 0。
// 数组中存储逆变换后的原始值 x：append(val) 时存入 x = (val - b) * a^(-1) % MOD（由费马小定理 a^(-1) ≡ a^(MOD-2)），addAll(inc) 令 b += inc，multAll(m) 令 a *= m 且 b *= m，getIndex(idx) 直接返回 (a * nums[idx] + b) % MOD。
// 【图示推演】
// 以 append(2) -> addAll(3) -> multAll(2) -> getIndex(0) 为例：
// 初始 a=1, b=0；append(2): x = (2-0)*1 = 2 -> nums=[2]
// addAll(3): b = 3；multAll(2): a = 2, b = 6
// getIndex(0): (2 * 2 + 6) % MOD = 10
// 【复杂度分析】
// 时间复杂度：append 为 O(log MOD)（快速幂求逆元），addAll / multAll / getIndex 均为 O(1)。
// 空间复杂度：O(n)，存储逆变换后的序列 nums。
// ============================================================================
// clang-format on

class Fancy {
    private static final int MOD = (int) 1e9 + 7;
    private List<Integer> nums = new ArrayList<>();
    private long a = 1, b;

    public void append(int val) {
        // 通过快速幂求模逆元，反推未受先前操作影响的初始值
        long x = (val - b + MOD) % MOD * qpow(a, MOD - 2) % MOD;
        nums.add((int) x);
    }

    public void addAll(int inc) {
        b = (b + inc) % MOD;
    }

    public void multAll(int m) {
        // 全局乘 m 时，线性变换参数 a 和 b 均乘 m
        a = a * m % MOD;
        b = b * m % MOD;
    }

    public int getIndex(int idx) {
        if (idx >= nums.size()) {
            return -1;
        }
        // 套用全局仿射变换还原真实值
        return (int) ((a * nums.get(idx) + b) % MOD);
    }

    private long qpow(long x, int n) {
        long res = 1;
        while (n > 0) {
            if ((n & 1) == 1) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
            n >>= 1;
        }
        return res;
    }
}

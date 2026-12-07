// clang-format off
// ============================================================================
// 2166. 设计位集 - 方法一：双数组（原串 + 补串）+ 计数维护
//
// 【题目描述】
// 位集 Bitset 是一种能以紧凑形式存储位的数据结构。
//
// 请你实现 Bitset 类。
//
// - Bitset(int size) 用 size 个位初始化 Bitset ，所有位都是 0 。
//
// - void fix(int idx) 将下标为 idx 的位上的值更新为 1 。如果值已经是 1 ，则不会发生任何改变。
//
// - void unfix(int idx) 将下标为 idx 的位上的值更新为 0 。如果值已经是 0 ，则不会发生任何改变。
//
// - void flip() 翻转 Bitset 中每一位上的值。换句话说，所有值为 0 的位将会变成 1 ，反之亦然。
//
// - boolean all() 检查 Bitset 中 每一位 的值是否都是 1 。如果满足此条件，返回 true ；否则，返回 false 。
//
// - boolean one() 检查 Bitset 中 是否 至少一位 的值是 1 。如果满足此条件，返回 true ；否则，返回 false 。
//
// - int count() 返回 Bitset 中值为 1 的位的 总数 。
//
// - String toString() 返回 Bitset 的当前组成情况。注意，在结果字符串中，第 i 个下标处的字符应该与 Bitset 中的第 i 位一致。
//
// 示例：
//
// 输入
// ["Bitset", "fix", "fix", "flip", "all", "unfix", "flip", "one", "unfix", "count", "toString"]
// [[5], [3], [1], [], [], [0], [], [], [0], [], []]
// 输出
// [null, null, null, null, false, null, null, true, null, 2, "01010"]
//
// 解释
// Bitset bs = new Bitset(5); // bitset = "00000".
// bs.fix(3); // 将 idx = 3 处的值更新为 1 ，此时 bitset = "00010" 。
// bs.fix(1); // 将 idx = 1 处的值更新为 1 ，此时 bitset = "01010" 。
// bs.flip(); // 翻转每一位上的值，此时 bitset = "10101" 。
// bs.all(); // 返回 False ，bitset 中的值不全为 1 。
// bs.unfix(0); // 将 idx = 0 处的值更新为 0 ，此时 bitset = "00101" 。
// bs.flip(); // 翻转每一位上的值，此时 bitset = "11010" 。
// bs.one(); // 返回 True ，至少存在一位的值为 1 。
// bs.unfix(0); // 将 idx = 0 处的值更新为 0 ，此时 bitset = "01010" 。
// bs.count(); // 返回 2 ，当前有 2 位的值为 1 。
// bs.toString(); // 返回 "01010" ，即 bitset 的当前组成情况。
//
// 提示：
//
// - 1 <= size <= 10^5
//
// - 0 <= idx <= size - 1
//
// - 至多调用 fix、unfix、flip、all、one、count 和 toString 方法 总共 10^5 次
//
// - 至少调用 all、one、count 或 toString 方法一次
//
// - 至多调用 toString 方法 5 次
//
// 【算法思路】
// 若 flip() 逐位取反，单次操作需 O(size)，在多次翻转时会超时。因此同时维护当前位串 a 与其按位取反的补串 b，并维护当前 1 的个数 cnt。
// fix/unfix 只需 O(1) 同步修改 a[idx]、b[idx] 与 cnt；flip() 只需 O(1) 交换 a 和 b 的引用并将 cnt 更新为 size - cnt；all/one/count 均可 O(1) 直接通过 cnt 判断，toString() 直接返回 a。
//
// 【图示推演】
// 以 size = 5 为例：
//   初始：a=「00000」, b=「11111」, cnt=0
//   fix(3), fix(1)：a=「01010」, b=「10101」, cnt=2
//   flip()：交换 a, b -> a=「10101」, b=「01010」, cnt=5-2=3
//   unfix(0)：a=「00101」, b=「11010」, cnt=2
//
// 【复杂度分析】
// - 时间复杂度：初始化与 toString 为 O(size)，fix、unfix、flip、all、one、count 均为 O(1)。
// - 空间复杂度：O(size)，用于存储原串 a 与补串 b。
// ============================================================================
// clang-format on

class Bitset {
    private char[] a;
    private char[] b;
    private int cnt;

    public Bitset(int size) {
        a = new char[size];
        b = new char[size];
        // 初始化当前位数组 a（全 '0'）与补数组 b（全 '1'）
        Arrays.fill(a, '0');
        Arrays.fill(b, '1');
    }

    public void fix(int idx) {
        // 将第 idx 位置 1 并同步更新计数 cnt 与补数组 b
        if (a[idx] == '0') {
            a[idx] = '1';
            ++cnt;
        }
        b[idx] = '0';
    }

    public void unfix(int idx) {
        if (a[idx] == '1') {
            a[idx] = '0';
            --cnt;
        }
        b[idx] = '1';
    }

    public void flip() {
        // 通过交换数组引用实现 O(1) 整体翻转，并更新 cnt
        char[] t = a;
        a = b;
        b = t;
        cnt = a.length - cnt;
    }

    public boolean all() {
        return cnt == a.length;
    }

    public boolean one() {
        return cnt > 0;
    }

    public int count() {
        return cnt;
    }

    public String toString() {
        return String.valueOf(a);
    }
}

/**
 * Your Bitset object will be instantiated and called as such:
 * Bitset obj = new Bitset(size);
 * obj.fix(idx);
 * obj.unfix(idx);
 * obj.flip();
 * boolean param_4 = obj.all();
 * boolean param_5 = obj.one();
 * int param_6 = obj.count();
 * String param_7 = obj.toString();
 */
// clang-format off
// ============================================================================
// 2166. 设计位集 - 方法一：双数组（原串 + 补串）+ 计数维护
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
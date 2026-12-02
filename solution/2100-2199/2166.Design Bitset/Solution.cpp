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
public:
    string a, b;
    int cnt = 0;

    Bitset(int size) {
        // 同时维护当前位串 a 与其按位取反的补串 b
        a = string(size, '0');
        b = string(size, '1');
    }

    void fix(int idx) {
        // 若该位原为 0 则置 1 并增加计数，同时同步更新补串 b
        if (a[idx] == '0') a[idx] = '1', ++cnt;
        b[idx] = '0';
    }

    void unfix(int idx) {
        if (a[idx] == '1') a[idx] = '0', --cnt;
        b[idx] = '1';
    }

    void flip() {
        // O(1) 交换 a 与 b 实现全体翻转，并更新 1 的个数为 size - cnt
        swap(a, b);
        cnt = a.size() - cnt;
    }

    bool all() {
        return cnt == a.size();
    }

    bool one() {
        return cnt > 0;
    }

    int count() {
        return cnt;
    }

    string toString() {
        return a;
    }
};

/**
 * Your Bitset object will be instantiated and called as such:
 * Bitset* obj = new Bitset(size);
 * obj->fix(idx);
 * obj->unfix(idx);
 * obj->flip();
 * bool param_4 = obj->all();
 * bool param_5 = obj->one();
 * int param_6 = obj->count();
 * string param_7 = obj->toString();
 */
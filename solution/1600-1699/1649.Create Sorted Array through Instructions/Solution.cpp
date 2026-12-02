// clang-format off
// ============================================================================
// 1649. 通过指令创建有序数组 - 方法一：树状数组
//
// 【算法思路】
// 依次插入 instructions[i] = x 时，需要统计已插入元素中严格小于 x 和严格大于 x 的个数。
// 使用树状数组维护各数值的出现频次：query(x - 1) 即严格小于 x 的元素个数，
// i - query(x) 即严格大于 x 的元素个数，取两者较小值累加至答案，再执行 update(x, 1)。
//
// 【图示推演】
// 示例：instructions = [1, 5, 6, 2]
//   i=0, x=1: query(0)=0, 0-query(1)=0 -> cost=0，插入 1
//   i=1, x=5: query(4)=1, 1-query(5)=0 -> cost=0，插入 5
//   i=2, x=6: query(5)=2, 2-query(6)=0 -> cost=0，插入 6
//   i=3, x=2: query(1)=1, 3-query(2)=2 -> cost=min(1,2)=1，总代价=1
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为指令长度，M 为元素最大值。
// 空间复杂度：O(M)，树状数组存储空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            // 沿 lowbit 向上更新所有包含 x 的树状数组节点
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x) {
            s += c[x];
            // 沿 lowbit 向下累加前缀频次和
            x -= x & -x;
        }
        return s;
    }

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    int createSortedArray(vector<int>& instructions) {
        int m = *max_element(instructions.begin(), instructions.end());
        BinaryIndexedTree tree(m);
        const int mod = 1e9 + 7;
        int ans = 0;
        for (int i = 0; i < instructions.size(); ++i) {
            int x = instructions[i];
            // 计算严格小于 x 与严格大于 x 的元素个数较小值
            int cost = min(tree.query(x - 1), i - tree.query(x));
            ans = (ans + cost) % mod;
            // 将当前元素 x 加入树状数组
            tree.update(x, 1);
        }
        return ans;
    }
};
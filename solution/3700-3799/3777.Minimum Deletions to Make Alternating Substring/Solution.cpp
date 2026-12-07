// clang-format off
// ============================================================================
// 3777. 使子字符串变交替的最少删除次数 - 方法一：树状数组
// 【算法思路】
// 子串 s[l..r] 变为交替串所需的最少删除次数，等于区间内相邻字符相等的对数。
// 构造辅助数组 nums，其中 nums[i] = 1 表示 s[i] == s[i-1]（i >= 1），否则为 0；用树状数组维护 nums 的前缀和。
// 单点翻转 s[j] 时，仅会改变 j 与 j-1、j+1 与 j 的相等关系，因此翻转 nums[j] 和 nums[j+1] 并在树状数组中做单点增量更新；区间查询直接返回 [l+1, r] 的区间和。
// 【图示推演】
// 以 s = 「ABA」, queries = [[2,1,2], [1,1], [2,0,2]] 为例：
// 初始 nums = [0, 0, 0]（无相邻相等）
// 查询 [2, 1, 2]: sum(nums[2..2]) = 0
// 修改 [1, 1]: s 变为 「AAA」，翻转 nums[1] 和 nums[2] -> nums = [0, 1, 1]
// 查询 [2, 0, 2]: sum(nums[1..2]) = 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，建树和每次修改/查询均为 O(log n)，其中 n 为字符串长度，q 为查询次数。
// 空间复杂度：O(n)，用于存储辅助数组 nums 和树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    int n;
    vector<int> c;

    BinaryIndexedTree(int n)
        : n(n)
        , c(n + 1, 0) {}

    // 树状数组单点增加 delta
    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
};

class Solution {
public:
    vector<int> minDeletions(string s, vector<vector<int>>& queries) {
        int n = s.size();
        vector<int> nums(n, 0);
        BinaryIndexedTree bit(n);

        for (int i = 1; i < n; i++) {
            // 记录 s[i] 与 s[i-1] 是否相等，并同步写入树状数组
            nums[i] = (s[i] == s[i - 1]);
            if (nums[i]) {
                bit.update(i + 1, 1);
            }
        }

        vector<int> ans;

        for (auto& q : queries) {
            if (q[0] == 1) {
                int j = q[1];

                // 翻转 s[j] 会使 nums[j] 取反，计算增量并更新树状数组
                int delta = (nums[j] ^ 1) - nums[j];
                nums[j] ^= 1;
                bit.update(j + 1, delta);

                if (j + 1 < n) {
                    delta = (nums[j + 1] ^ 1) - nums[j + 1];
                    nums[j + 1] ^= 1;
                    bit.update(j + 2, delta);
                }
            } else {
                int l = q[1];
                int r = q[2];
                // 区间 [l+1, r] 的 nums 和即为最少删除次数
                ans.push_back(bit.query(r + 1) - bit.query(l + 1));
            }
        }
        return ans;
    }
};

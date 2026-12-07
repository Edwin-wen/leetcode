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
    int n;
    int[] c;

    BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    // 树状数组单点更新操作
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
}

class Solution {
    public int[] minDeletions(String s, int[][] queries) {
        int n = s.length();
        int[] nums = new int[n];
        BinaryIndexedTree bit = new BinaryIndexedTree(n);

        for (int i = 1; i < n; i++) {
            // 初始化相邻字符相等标记并加入树状数组
            nums[i] = (s.charAt(i) == s.charAt(i - 1)) ? 1 : 0;
            if (nums[i] == 1) {
                bit.update(i + 1, 1);
            }
        }

        int cnt = 0;
        for (int[] q : queries) {
            if (q[0] == 2) {
                cnt++;
            }
        }

        int[] ans = new int[cnt];
        int idx = 0;

        for (int[] q : queries) {
            if (q[0] == 1) {
                int j = q[1];

                // 翻转 s[j] 后更新 nums[j] 的状态与树状数组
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
                // 查询区间 [l+1, r] 的相邻相等个数
                ans[idx++] = bit.query(r + 1) - bit.query(l + 1);
            }
        }
        return ans;
    }
}

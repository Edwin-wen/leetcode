// clang-format off
// ============================================================================
// 1601. 最多可达成的换楼请求数目 - 方法一：二进制枚举
//
// 【算法思路】
// 请求总数 m <= 16，可用一个 m 位二进制掩码 mask 表示采纳哪些请求：第 i 位为 1 表示采纳第 i 条请求，为 0 表示不采纳。
// 一个请求子集可行当且仅当每栋楼的员工净变化量均为 0（迁出减 1、迁入加 1 后全部为 0）。
// 枚举 mask ∈ [0, 2^m)，先统计其二进制中 1 的个数 cnt；仅当 cnt > ans 时才校验每栋楼的净变化是否全为 0，若可行则更新 ans = cnt。
//
// 【图示推演】
// 以 n = 3, requests = [[0,1], [1,2], [2,0], [0,2]] 为例（m = 4）：
//   mask = 0111 (选前 3 条请求, cnt = 3):
//     [0,1]: cnt[0]=-1, cnt[1]=+1
//     [1,2]: cnt[1]=0,  cnt[2]=+1
//     [2,0]: cnt[2]=0,  cnt[0]=0 -> 全为 0，可行！更新 ans = 3
//   mask = 1111 (cnt = 4): cnt[0]=-1, cnt[2]=+1 -> 不可行
//   最终返回 ans = 3。
//
// 【复杂度分析】
// 时间复杂度：O(2^m * (m + n))，共枚举 2^m 个掩码，每次校验耗时 O(m + n)。
// 空间复杂度：O(n)，用于记录每栋楼的净变化数组 cnt。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int[][] requests;

    public int maximumRequests(int n, int[][] requests) {
        m = requests.length;
        this.n = n;
        this.requests = requests;
        int ans = 0;
        for (int mask = 0; mask < 1 << m; ++mask) {
            int cnt = Integer.bitCount(mask);
            // 仅当当前掩码选中条数大于 ans 时再校验净变化
            if (ans < cnt && check(mask)) {
                ans = cnt;
            }
        }
        return ans;
    }

    private boolean check(int mask) {
        int[] cnt = new int[n];
        for (int i = 0; i < m; ++i) {
            if ((mask >> i & 1) == 1) {
                // 对选中请求分别扣减迁出楼并增加迁入楼计数
                int f = requests[i][0], t = requests[i][1];
                --cnt[f];
                ++cnt[t];
            }
        }
        for (int v : cnt) {
            // 只要有一栋楼净变化非零即不可行
            if (v != 0) {
                return false;
            }
        }
        return true;
    }
}
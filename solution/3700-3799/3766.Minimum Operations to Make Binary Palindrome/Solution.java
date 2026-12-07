// clang-format off
// ============================================================================
// 3766. 将数字变成二进制回文数的最少操作 - 方法一：预处理 + 二分查找
//
// 【算法思路】
// 由于 1 <= nums[i] <= 5000，距离任意 nums[i] 最近的二进制回文数必定落在 [0, 2^14) 范围内。
// 预先枚举 [0, 2^14) 中的每个整数，判断其二进制字符串是否回文，按升序收集所有二进制回文数存入数组 p。
// 对于查询的每个 x = nums[k]，在有序数组 p 中二分查找第一个 >= x 的位置 i，最近的二进制回文数必在 p[i]（右邻）与 p[i - 1]（左邻）之中，取 min(p[i] - x, x - p[i - 1]) 即可。
//
// 【图示推演】
// 预处理得到升序二进制回文数表 p = [0, 1, 3, 5, 7, 9, 15, ...]
// 查询 x = 6 (二进制 110):
//   二分找到首个 >= 6 的位置: p[4] = 7 (111), 左邻 p[3] = 5 (101)
//   最少操作次数 = min(7 - 6, 6 - 5) = 1
// 查询 x = 12 (二进制 1100):
//   二分找到 p[6] = 15 (1111), 左邻 p[5] = 9 (1001)
//   最少操作次数 = min(15 - 12, 12 - 9) = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为 nums 长度，M 为预处理得到的二进制回文数个数（预处理为常量级一次性开销）。
// 空间复杂度：O(M)，用于存储预处理出的所有二进制回文数。
// ============================================================================
// clang-format on

class Solution {
    private static final List<Integer> p = new ArrayList<>();

    static {
        int N = 1 << 14;
        for (int i = 0; i < N; i++) {
            String s = Integer.toBinaryString(i);
            String rs = new StringBuilder(s).reverse().toString();
            // 预处理 [0, 2^14) 内的所有二进制回文数并按升序存入 p
            if (s.equals(rs)) {
                p.add(i);
            }
        }
    }

    public int[] minOperations(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, Integer.MAX_VALUE);
        for (int k = 0; k < n; ++k) {
            int x = nums[k];
            // 二分查找第一个大于等于 x 的二进制回文数下标 i
            int i = binarySearch(p, x);
            if (i < p.size()) {
                ans[k] = Math.min(ans[k], p.get(i) - x);
            }
            if (i >= 1) {
                // 比较右邻 p[i] 与左邻 p[i-1] 所需操作次数取较小值
                ans[k] = Math.min(ans[k], x - p.get(i - 1));
            }
        }

        return ans;
    }

    private int binarySearch(List<Integer> p, int x) {
        int l = 0, r = p.size();
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (p.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}

// clang-format off
// ============================================================================
// 1998. 数组的最大公因数排序 - 方法一：埃氏筛质因数分解 + 并查集
// 【算法思路】
// 若两个数最大公因数大于 1，则它们共享至少一个质因子，可通过交换连通；由传递性，所有共享质因子链条的数同属一个可任意重排的连通块。
// 先用埃氏筛预处理 2..max(nums) 中每个数的所有质因子，再使用并查集将数组中的每个数与其各个质因子合并。
// 最后将原数组排序得到目标数组 s，逐位检查：若 s[i] != nums[i] 且两者不在同一连通块，则无法排序，返回 false。
// 【图示推演】
// 以 nums = [7, 21, 3] 为例，排序目标 s = [3, 7, 21]：
//   质因子：f[7]=[7], f[21]=[3,7], f[3]=[3]
//   并查集合并：7─7, 21─3, 21─7, 3─3  ==>  连通块 {3, 7, 21}
//   逐位校验：i=0(7↔3 同块), i=1(21↔7 同块), i=2(3↔21 同块) ==> true
// 【复杂度分析】
// 时间复杂度：O(M log log M + n log n + n log M * α(M))，其中 M = max(nums)，n = nums.length。
// 空间复杂度：O(M log log M + n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> p;

    bool gcdSort(vector<int>& nums) {
        int n = 100010;
        p.resize(n);
        // 初始化并查集父节点数组，每个元素自成一集合
        for (int i = 0; i < n; ++i) p[i] = i;
        int mx = 0;
        for (auto num : nums) mx = max(mx, num);
        unordered_map<int, vector<int>> f;
        for (int i = 2; i <= mx; ++i) {
            if (!f[i].empty()) continue;
            // 埃氏筛：将质数 i 加入其所有倍数 j 的质因子列表
            for (int j = i; j <= mx; j += i) f[j].push_back(i);
        }
        for (int i : nums) {
            // 将数组中每个数 i 与其所有质因子 j 合并到同一连通块
            for (int j : f[i]) p[find(i)] = find(j);
        }
        vector<int> s = nums;
        sort(s.begin(), s.end());
        for (int i = 0; i < nums.size(); ++i) {
            // 若目标值与原值不同且不在同一连通块，则无法交换到位
            if (s[i] != nums[i] && find(s[i]) != find(nums[i])) return false;
        }
        return true;
    }

    int find(int x) {
        // 路径压缩查找根节点
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};
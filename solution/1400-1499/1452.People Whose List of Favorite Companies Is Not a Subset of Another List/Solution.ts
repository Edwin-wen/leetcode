// ============================================================================
// 1452. 收藏清单 - 方法一：字符串离散化 + 集合子集判定
// 【算法思路】
// 先用哈希表将每个公司名称映射为唯一整数编号，把每个人的收藏清单转化为整数哈希集合 nums[i]，避免重复比较长字符串。
// 双重循环枚举每对用户 (i, j)（i != j），检查 nums[i] 是否为 nums[j] 的子集；若不存在任何 j 包含 i，则将下标 i 加入答案。
// 【图示推演】
// 离散化：leetcode=0, google=1, facebook=2, microsoft=3, amazon=4
// nums = [{0,1,2}, {1,3}, {1,2}, {1}, {4}]
// nums[2]={1,2} 是 nums[0] 的子集 -> 排除 2；nums[3]={1} 是 nums[0] 的子集 -> 排除 3
// 剩余下标：[0, 1, 4]
// 【复杂度分析】
// 时间复杂度 O(n * m * k + n^2 * m)，空间复杂度 O(n * m)，其中 n 为用户数，m 为清单平均长度，k 为公司名平均长度。
// ============================================================================

function peopleIndexes(favoriteCompanies: string[][]): number[] {
    const n = favoriteCompanies.length;
    const d: Map<string, number> = new Map();
    let idx = 0;
    const nums: Set<number>[] = Array.from({ length: n }, () => new Set<number>());

    for (let i = 0; i < n; i++) {
        for (const s of favoriteCompanies[i]) {
            if (!d.has(s)) {
                // 将公司名称离散化为整数编号
                d.set(s, idx++);
            }
            nums[i].add(d.get(s)!);
        }
    }

    const check = (a: Set<number>, b: Set<number>): boolean => {
        // 判断集合 a 是否为集合 b 的子集
        for (const x of a) {
            if (!b.has(x)) {
                return false;
            }
        }
        return true;
    };

    const ans: number[] = [];
    for (let i = 0; i < n; i++) {
        let ok = true;
        for (let j = 0; j < n && ok; j++) {
            // 若存在其他用户 j 包含当前用户 i 的清单，则排除 i
            if (i !== j && check(nums[i], nums[j])) {
                ok = false;
            }
        }
        if (ok) {
            ans.push(i);
        }
    }

    return ans;
}

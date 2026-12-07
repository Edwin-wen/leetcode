// ============================================================================
// 3474. 字典序最小的生成字符串 - 方法一：贪心
// 【算法思路】
// 构造长度为 n + m - 1 的结果数组 ans，为使字典序最小，初始时将所有位置填为 「a」，并用 fixed 数组标记被 「T」 约束强制固定的位置。
// 第一遍遍历 str1：遇到 「T」 时将 ans[i..i+m-1] 强制赋值为 str2 并标记 fixed；若某位置已被固定且与当前要求的字符冲突，说明无解直接返回空串。
// 第二遍遍历 str1：遇到 「F」 时检查 ans[i..i+m-1] 是否恰好等于 str2；若相等，则必须破坏匹配——贪心地从右往左寻找第一个未固定位置改为 「b」（尽量不影响更靠左的字典序），若全被固定则无解。
// 【图示推演】
// 以 str1 = 「TFTF」, str2 = 「ab」 为例（n=4, m=2，总长 5）：
//   初始：ans = [a, a, a, a, a], fixed = [F, F, F, F, F]
//   处理 T (i=0, 2)：
//     i=0 -> ans[0..1]=「ab」, fixed=[T, T, F, F, F]
//     i=2 -> ans[2..3]=「ab」, fixed=[T, T, T, T, F] -> ans = 「ababa」
//   处理 F (i=1, 3)：
//     i=1 -> 子串 「ba」 != 「ab」，已满足
//     i=3 -> 子串 「ba」 != 「ab」，已满足
//   最终返回 「ababa」。
// 【复杂度分析】
// 时间复杂度：O(n * m)，其中 n、m 分别为 str1 与 str2 的长度，两轮遍历中每个位置至多检查长度为 m 的子串。
// 空间复杂度：O(n + m)，用于存储结果数组 ans 与固定标记数组 fixed。
// ============================================================================

function generateString(s: string, t: string): string {
    const n = s.length,
        m = t.length;
    // 初始化结果数组全为 「a」 并用 fixed 跟踪被 T 约束固定的位置
    const ans: string[] = new Array(n + m - 1).fill('a');
    const fixed: boolean[] = new Array(n + m - 1).fill(false);

    for (let i = 0; i < n; i++) {
        if (s[i] !== 'T') continue;
        for (let j = 0; j < m; j++) {
            const k = i + j;
            // 遇到重叠的 T 约束冲突时直接返回空字符串
            if (fixed[k] && ans[k] !== t[j]) return '';
            ans[k] = t[j];
            fixed[k] = true;
        }
    }

    for (let i = 0; i < n; i++) {
        if (s[i] !== 'F') continue;

        // 检查 F 约束区间内的子串是否与 t 完全一致
        let same = true;
        for (let j = 0; j < m; j++) {
            if (ans[i + j] !== t[j]) {
                same = false;
                break;
            }
        }
        if (!same) continue;

        let ok = false;
        // 倒序查找最右侧未固定位置改为 「b」，尽量保持左侧字典序最小
        for (let j = i + m - 1; j >= i; j--) {
            if (!fixed[j]) {
                ans[j] = 'b';
                ok = true;
                break;
            }
        }
        if (!ok) return '';
    }

    return ans.join('');
}

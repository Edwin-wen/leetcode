// ============================================================================
// 3628. 插入一个字母的最大子序列数 - 方法一：枚举
// 【算法思路】
// 先遍历字符串，维护当前位置左侧 L 的数量 l 与右侧 T 的数量 r：每遇到 C，以它为中心的 LCT 子序列数为 l * r，累加得到原串的 LCT 子序列总数 ans。
// 最多插入一个字母时，只有三种最优增益：在最左插 L 可增加原串中 CT 子序列数，在最右插 T 可增加原串中 LC 子序列数，在某位置插 C 可增加该处 l * r；取三者最大值 mx 加到 ans 即可。
// 【图示推演】
// 示例 s = 「LMCT」：
//   初始 r = 1(T总数), l = 0
//   扫 L: l=1, l*r=1 | 扫 M: l*r=1 | 扫 C: ans+=1*1=1, l*r=1 | 扫 T: r=0
//   插入增益：插 C 得 mx=1，插 T 得 calc(「LC」)=1，插 L 得 calc(「CT」)=1 -> 总计 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，仅需常数次线性扫描；空间复杂度：O(1)。
// ============================================================================

function numOfSubsequences(s: string): number {
    // 统计原串中二元子序列 t（如 LC 或 CT）的出现次数
    const calc = (t: string): number => {
        let [cnt, a] = [0, 0];
        for (const c of s) {
            if (c === t[1]) cnt += a;
            if (c === t[0]) a++;
        }
        return cnt;
    };

    let [l, r] = [0, 0];
    for (const c of s) {
        if (c === 'T') r++;
    }

    let [ans, mx] = [0, 0];
    for (const c of s) {
        if (c === 'T') r--;
        // 当前字符为 C，累加左侧 L 数与右侧 T 数的乘积
        if (c === 'C') ans += l * r;
        if (c === 'L') l++;
        // 记录在当前位置插入 C 可获得的最大新增 LCT 数量
        mx = Math.max(mx, l * r);
    }

    // 与插入 T（增加 LC）和插入 L（增加 CT）的增益取最大值
    mx = Math.max(mx, calc('LC'));
    mx = Math.max(mx, calc('CT'));
    ans += mx;
    return ans;
}

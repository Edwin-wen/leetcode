// ============================================================================
// 1370. 上升下降字符串 - 方法一：计数 + 模拟
// 【算法思路】
// 用长度为 26 的数组 cnt 统计每个小写字母的出现次数。
// 反复执行两轮扫描：先从 a 到 z 升序遍历，每遇到剩余次数大于 0 的字符就追加到结果并减一；再从 z 到 a 降序遍历执行相同操作，直到结果长度等于原字符串长度。
// 【图示推演】
// s = 「aaaabbbbcccc」 -> cnt: a=4, b=4, c=4
// 第1轮升序: +「abc」(余3,3,3); 降序: +「cba」(余2,2,2)
// 第2轮升序: +「abc」(余1,1,1); 降序: +「cba」(余0,0,0) => 「abccbaabccba」
// 【复杂度分析】
// 时间复杂度：O(n * |Sigma|)，空间复杂度：O(|Sigma|)，其中 n 为字符串长度，|Sigma| = 26。
// ============================================================================

/**
 * @param {string} s
 * @return {string}
 */
var sortString = function (s) {
    const cnt = Array(26).fill(0);
    for (const c of s) {
        // 统计每个小写字母的出现次数
        ++cnt[c.charCodeAt(0) - 'a'.charCodeAt(0)];
    }
    const ans = [];
    while (ans.length < s.length) {
        for (let i = 0; i < 26; ++i) {
            // 从 a 到 z 升序取出剩余字符
            if (cnt[i]) {
                ans.push(String.fromCharCode(i + 'a'.charCodeAt(0)));
                --cnt[i];
            }
        }
        for (let i = 25; i >= 0; --i) {
            // 从 z 到 a 降序取出剩余字符
            if (cnt[i]) {
                ans.push(String.fromCharCode(i + 'a'.charCodeAt(0)));
                --cnt[i];
            }
        }
    }
    return ans.join('');
};

// ============================================================================
// 3913. 按频率对元音排序 - 方法一：计数 + 自定义排序
// 【算法思路】
// 仅需重排元音且辅音原位不动，同频元音保持首次出现的相对顺序。
// 第一遍扫描统计各元音出现频次 cnt，并将首次出现的元音依次存入列表 vowels；按频次降序对 vowels 排序后，第二遍扫描将原元音位置依次替换为当前指针指向的元音，频次耗尽则指针右移。
// 【图示推演】
// 以 s = 「leetcode」 为例：
// 第 1 遍扫描: 元音首次出现顺序 vowels = ['e', 'o']，频次 cnt = {'e': 3, 'o': 1}
// 按频次降序排序: vowels = ['e', 'o']
// 第 2 遍回填元音位(下标 1,2,5,7): 依次填入 'e', 'e', 'e', 'o'
// 最终结果: 「leetcedo」
// 【复杂度分析】
// 时间复杂度：O(n + |Sigma| log |Sigma|)，其中 |Sigma| <= 5 为元音种类数，整体为 O(n)。
// 空间复杂度：O(n)，用于构造结果字符串。
// ============================================================================

function sortVowels(s: string): string {
    const st = new Set('aeiou');
    const vowels: string[] = [];
    const cnt: Map<string, number> = new Map();
    for (const c of s) {
        if (!st.has(c)) {
            continue;
        }
        // 按首次出现顺序记录元音，并统计各元音频次
        if (!cnt.has(c)) {
            vowels.push(c);
        }
        cnt.set(c, (cnt.get(c) || 0) + 1);
    }
    // 按出现频次降序排序元音种类
    vowels.sort((a, b) => (cnt.get(b) || 0) - (cnt.get(a) || 0));
    const ans = s.split('');
    let i = 0;
    for (let k = 0; k < s.length; k++) {
        let c = s[k];
        if (!st.has(c)) {
            continue;
        }
        c = vowels[i];
        ans[k] = c;
        cnt.set(c, (cnt.get(c) || 0) - 1);
        // 当前元音频次耗尽后，指针移向下一个元音
        if (cnt.get(c) === 0) {
            i++;
        }
    }
    return ans.join('');
}

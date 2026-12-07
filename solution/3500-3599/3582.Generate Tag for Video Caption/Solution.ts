// ============================================================================
// 3582. 为视频标题生成标签 - 方法一：模拟
//
// 【算法思路】
// 按空白字符将标题 caption 拆分为单词列表，初始化结果以 '#' 开头。
// 首个单词全部转为小写，其余每个单词转为首字母大写、后续字母小写的驼峰形式并依次拼接。
// 若拼接过程中或拼接后长度超过 100，则截断保留前 100 个字符返回。
//
// 【图示推演】
// 以 caption = 「can I Go There」 为例：
// 分词结果：[「can」, 「I」, 「Go」, 「There」]
// 首词全小写：#can
// 后续词首字母大写：#can + I + Go + There -> #canIGoThere
// 长度 <= 100，直接返回 #canIGoThere
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为标题字符串长度。
// ============================================================================

function generateTag(caption: string): string {
    const words = caption.trim().split(/\s+/);
    let ans = '#';
    for (let i = 0; i < words.length; i++) {
        // 先将当前单词全部转为小写
        const word = words[i].toLowerCase();
        if (i === 0) {
            ans += word;
        } else {
            // 非首个单词将首字母转为大写并拼接剩余部分
            ans += word.charAt(0).toUpperCase() + word.slice(1);
        }
        if (ans.length >= 100) {
            // 达到或超过 100 个字符时立即截断并结束循环
            ans = ans.slice(0, 100);
            break;
        }
    }
    return ans;
}

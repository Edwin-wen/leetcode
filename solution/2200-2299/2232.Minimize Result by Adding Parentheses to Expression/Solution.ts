// ============================================================================
// 2232. 向表达式添加括号后的最小结果 - 方法一：枚举左右括号的插入位置
// 【算法思路】
// 将表达式按加号拆分为左操作数 l 和右操作数 r，字符串总长度不超过 10，可直接枚举所有合法的括号插入位置。
// 左括号插在 l 的第 i 位前（0 <= i < m），右括号插在 r 的第 j 位后（0 <= j < n），表达式变为 a * (c) * b。
// 其中括号内 c = int(l[i:]) + int(r[:j+1])，括号外左侧 a 与右侧 b 若为空串则视为乘数 1，取最小乘积对应的拼法即可。
// 【图示推演】
// 以 expression = 「247+38」 为例，l = 「247」, r = 「38」：
// i=0, j=0: (247+3)8  -> 1 * 250 * 8 = 2000
// i=0, j=1: (247+38)  -> 1 * 285 * 1 = 285
// i=1, j=0: 2(47+3)8  -> 2 * 50 * 8  = 800
// i=1, j=1: 2(47+38)  -> 2 * 85 * 1  = 170 (当前最小)
// 最终返回 「2(47+38)」。
// 【复杂度分析】
// 时间复杂度：O(m * n * (m + n))，其中 m, n 分别为加号左右两段的长度，总长度不超过 10。
// 空间复杂度：O(m + n)，用于存储拆分与拼接的字符串。
//
// 【语言实现说明】
// TypeScript 版本用四个字符数组 arr1~arr4 分别维护括号外左、括号内左、括号内右、括号外右，通过 shift/pop 动态移动括号边界。
// ============================================================================

function minimizeResult(expression: string): string {
    const [n1, n2] = expression.split('+');
    let minSum = Number.MAX_SAFE_INTEGER;
    let ans = '';
    let arr1 = [],
        arr2 = n1.split(''),
        arr3 = n2.split(''),
        arr4 = [];
    while (arr2.length) {
        ((arr3 = n2.split('')), (arr4 = []));
        while (arr3.length) {
            // 计算当前四个分段对应的表达式值 (arr2 + arr3) * arr1 * arr4
            let cur = (getNum(arr2) + getNum(arr3)) * getNum(arr1) * getNum(arr4);
            if (cur < minSum) {
                minSum = cur;
                ans = `${arr1.join('')}(${arr2.join('')}+${arr3.join('')})${arr4.join('')}`;
            }
            // 将右括号向左移动一位（arr3 尾元素移至 arr4 头部）
            arr4.unshift(arr3.pop());
        }
        // 将左括号向右移动一位（arr2 首元素移至 arr1 尾部）
        arr1.push(arr2.shift());
    }
    return ans;
}

function getNum(arr: Array<string>): number {
    // 辅助函数：空数组视为乘数 1，否则转为对应整数
    return arr.length ? Number(arr.join('')) : 1;
}

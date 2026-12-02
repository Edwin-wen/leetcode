// ============================================================================
// 726. 原子的数量 - 方法一：逆序扫描 + 栈维护括号倍数
//
// 【算法思路】
// 由于下标系数总是写在原子或右括号右侧，采用从右向左逆序扫描可以直接在进入括号前获知外层倍数。
// 遇到数字时解析完整整数 freq；遇到右括号「)」时将当前 multiplier 压栈并乘以 max(freq, 1)，清零 freq。
// 遇到左括号「(」时弹栈恢复外层倍数；遇到小写或大写字母时拼出完整原子名，将 max(freq, 1) * multiplier 计入哈希表。
// 最后提取所有原子名按字典序排序，输出原子名及大于 1 的计数。
//
// 【图示推演】
// formula = 「Mg(OH)2」, 初始 multiplier = 1, freq = 0, stk = []
// i=6 「2」 -> freq = 2
// i=5 「)」 -> stk.push(1), multiplier = 1*2 = 2, freq = 0
// i=4 「H」 -> cnt[H] += 1*2 = 2;  i=3 「O」 -> cnt[O] += 1*2 = 2
// i=2 「(」 -> multiplier = stk.pop() = 1
// i=1..0 「Mg」 -> cnt[Mg] += 1*1 = 1 -> 排序输出 「H2MgO2」
//
// 【复杂度分析】
// 时间复杂度 O(n + k log k)，空间复杂度 O(n)，其中 n 为化学式长度，k 为不同原子种类数。
// ============================================================================

/**
 * @param {string} formula
 * @return {string}
 */
var countOfAtoms = function (formula) {
    const cnt = new Map();
    const stack = [];
    let multiplier = 1;
    let freq = 0;
    for (let i = formula.length - 1; i >= 0; --i) {
        const ch = formula.charCodeAt(i);
        // ASCII 97..122 为小写字母，向左扫描至大写首字母构成完整元素名
        if (ch >= 97 && ch <= 122) {
            const end = i--;
            while (i >= 0 && formula.charCodeAt(i) >= 97 && formula.charCodeAt(i) <= 122) {
                --i;
            }
            const key = formula.slice(i, end + 1);
            // 把 max(freq, 1) * multiplier 计入该原子的总数并重置 freq
            cnt.set(key, (cnt.get(key) ?? 0) + Math.max(freq, 1) * multiplier);
            freq = 0;
        } else if (ch >= 65 && ch <= 90) {
            const key = formula[i];
            cnt.set(key, (cnt.get(key) ?? 0) + Math.max(freq, 1) * multiplier);
            freq = 0;
        } else if (ch >= 48 && ch <= 57) {
            freq = ch - 48;
            let p = 10;
            // ASCII 48..57 为数字，从右向左按位权 p 累加成完整数字
            while (
                i - 1 >= 0 &&
                formula.charCodeAt(i - 1) >= 48 &&
                formula.charCodeAt(i - 1) <= 57
            ) {
                freq += p * (formula.charCodeAt(--i) - 48);
                p *= 10;
            }
        } else if (formula[i] === ')') {
            // 遇右括号将当前倍数入栈并叠乘括号后的倍数字段
            stack.push(multiplier);
            multiplier *= Math.max(freq, 1);
            freq = 0;
        } else {
            // 遇左括号从栈中恢复外层倍数
            multiplier = stack.pop();
        }
    }
    return [...cnt.entries()]
        .sort(([a], [b]) => a.localeCompare(b))
        .map(([k, v]) => (v > 1 ? k + v : k))
        .join('');
};

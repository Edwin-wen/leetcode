// ============================================================================
// 3606. 优惠券校验器 - 方法一：模拟
//
// 【算法思路】
// 用哈希集合保存四个合法业务类别：electronics、grocery、pharmacy、restaurant（恰好按字典序排列）。
// 遍历所有优惠券，筛选同时满足 isActive[i] 为真、业务类别合法、且 code[i] 非空且仅含字母数字或下划线的下标加入 idx。
// 对有效下标按 (businessLine[i], code[i]) 升序排序，最后依次取出对应的 code[i] 返回。
//
// 【图示推演】
// 以 code = [「SAVE20」,「」,「PHARMA5」,「SAVE@20」] 为例：
// i=0: 激活+restaurant+合法字符 -> 有效
// i=1: code 为空 -> 无效；i=3: 含 '@' -> 无效
// i=2: 激活+pharmacy+合法字符 -> 有效
// 按 (businessLine, code) 排序：pharmacy < restaurant -> [「PHARMA5」, 「SAVE20」]
//
// 【复杂度分析】
// 时间复杂度 O(n log n + L)，空间复杂度 O(n)，其中 n 为优惠券数，L 为字符串总长。
// ============================================================================

function validateCoupons(code: string[], businessLine: string[], isActive: boolean[]): string[] {
    const idx: number[] = [];
    const bs = new Set(['electronics', 'grocery', 'pharmacy', 'restaurant']);

    const check = (s: string): boolean => {
        if (s.length === 0) return false;
        for (let i = 0; i < s.length; i++) {
            const c = s[i];
            // 用正则校验每个字符是否为字母、数字或下划线
            if (!/[a-zA-Z0-9_]/.test(c)) {
                return false;
            }
        }
        return true;
    };

    for (let i = 0; i < code.length; i++) {
        // 同时校验激活状态、合法业务类别及标识符字符合法性
        if (isActive[i] && bs.has(businessLine[i]) && check(code[i])) {
            idx.push(i);
        }
    }

    // 按业务类别升序、标识符字典序升序对有效下标排序
    idx.sort((i, j) => {
        if (businessLine[i] !== businessLine[j]) {
            return businessLine[i] < businessLine[j] ? -1 : 1;
        }
        return code[i] < code[j] ? -1 : 1;
    });

    return idx.map(i => code[i]);
}

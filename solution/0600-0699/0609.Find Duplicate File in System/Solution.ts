// ============================================================================
// 609. 在系统中查找重复文件 - 方法一：哈希表
//
// 【算法思路】
// 题目中每个目录字符串以空格分隔目录路径和若干「文件名(内容)」条目。利用哈希表以文件内容为键、完整文件路径列表为值进行聚合。
// 遍历结束后，哈希表中对应列表长度大于 1 的桶即表示内容完全相同的重复文件组。
//
// 【图示推演】
// paths = [「root/a 1.txt(abcd) 2.txt(efgh)」, 「root/c 3.txt(abcd)」]
//   解析并写入哈希表 d[content]:
//     「abcd」 -> [「root/a/1.txt」, 「root/c/3.txt」]  (长度 2 > 1)
//     「efgh」 -> [「root/a/2.txt」]                   (长度 1, 忽略)
//   输出: [[「root/a/1.txt」, 「root/c/3.txt」]]
//
// 【复杂度分析】
// 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为 paths 中所有字符串的总字符长度。
// ============================================================================

function findDuplicate(paths: string[]): string[][] {
    const d = new Map<string, string[]>();
    for (const p of paths) {
        // 解构出根目录路径和所有文件项
        const [root, ...fs] = p.split(' ');
        for (const f of fs) {
            // 通过括号正则拆出文件名和文件内容
            const [name, content] = f.split(/\(|\)/g).filter(Boolean);
            const t = d.get(content) ?? [];
            t.push(root + '/' + name);
            d.set(content, t);
        }
    }
    return [...d.values()].filter(e => e.length > 1);
// 筛出成员数量大于 1 的重复路径集合
}

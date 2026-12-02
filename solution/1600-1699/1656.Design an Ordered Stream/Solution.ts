// ============================================================================
// 1656. 设计有序流 - 方法一：数组模拟
//
// 【算法思路】
// 使用长度为 n + 1 的数组 data 按编号 1~n 存储字符串，指针 ptr 初始指向 1。
// 每次调用 insert(idKey, value) 时，先将 value 存入 data[idKey]；
// 然后只要 ptr 未越界且 data[ptr] 非空，就不断将 data[ptr] 加入结果列表并将 ptr 右移一位。
//
// 【图示推演】
// 示例：n = 5，ptr = 1
//   insert(3, c): data=[_, _, _, c, _, _]，data[1] 空 -> 返回 []，ptr=1
//   insert(1, a): data=[_, a, _, c, _, _]，连续输出 [a] -> ptr=2
//   insert(2, b): data=[_, a, b, c, _, _]，连续输出 [b, c] -> ptr=4
//
// 【复杂度分析】
// 时间复杂度：均摊 O(1)，n 次插入过程中指针 ptr 总共最多右移 n 次，总时间 O(n)。
// 空间复杂度：O(n)，数组 data 存储最多 n 个字符串。
// ============================================================================

class OrderedStream {
    private ptr: number;
    private data: string[];

    constructor(n: number) {
        // 初始化指针 ptr 为 1 并分配容量为 n+1 的数组
        this.ptr = 1;
        this.data = Array(n + 1);
    }

    insert(idKey: number, value: string): string[] {
        // 将新值写入对应 idKey 位置
        this.data[idKey] = value;
        const ans: string[] = [];
        // 从 ptr 起连续输出已到达的值并递增 ptr
        while (this.data[this.ptr]) {
            ans.push(this.data[this.ptr++]);
        }
        return ans;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * var obj = new OrderedStream(n)
 * var param_1 = obj.insert(idKey,value)
 */

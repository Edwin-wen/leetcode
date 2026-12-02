// ============================================================================
// 359. 日志速率限制器 - 方法一：哈希表记录下次可打印时间
//
// 【算法思路】
// 每条唯一消息在时间 t 成功打印后，在 [t, t + 9] 内均不允许再次打印，下一次允许打印的最早时间为 t + 10。
// 使用哈希表 ts 记录每条消息对应的「下一次允许打印的时间戳」。
// 当收到 (timestamp, message) 时：若表中记录的允许时间大于当前 timestamp，则拒绝打印返回 false；否则更新 ts[message] = timestamp + 10 并返回 true。
//
// 【图示推演】
// 依次收到: (1, 「foo」), (2, 「bar」), (3, 「foo」), (10, 「foo」), (11, 「foo」)：
//   t=1 「foo」 : 未记录 -> 允许(true),  ts[「foo」]=11
//   t=2 「bar」 : 未记录 -> 允许(true),  ts[「bar」]=12
//   t=3 「foo」 : 3 < 11 -> 拒绝(false)
//   t=10 「foo」: 10 < 11 -> 拒绝(false)
//   t=11 「foo」: 11 >= 11 -> 允许(true), ts[「foo」]=21
//
// 【复杂度分析】
// 时间复杂度：每次 shouldPrintMessage() 为 O(1)。
// 空间复杂度：O(M)，其中 M 为出现过的不同消息总数。
// ============================================================================

/**
 * Initialize your data structure here.
 */
var Logger = function () {
    this.limiter = {};
};

/**
 * Returns true if the message should be printed in the given timestamp, otherwise returns false.
        If this method returns false, the message will not be printed.
        The timestamp is in seconds granularity. 
 * @param {number} timestamp 
 * @param {string} message
 * @return {boolean}
 */
Logger.prototype.shouldPrintMessage = function (timestamp, message) {
    // 获取该消息下次可打印时间戳，未出现过默认 0
    const t = this.limiter[message] || 0;
    // 未达到冷却期限则禁止打印
    if (t > timestamp) {
        return false;
    }
    // 打印成功后设置未来 10 秒后的解禁时间
    this.limiter[message] = timestamp + 10;
    return true;
};

/**
 * Your Logger object will be instantiated and called as such:
 * var obj = new Logger()
 * var param_1 = obj.shouldPrintMessage(timestamp,message)
 */

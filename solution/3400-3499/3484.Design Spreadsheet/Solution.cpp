// clang-format off
// ============================================================================
// 3484. 设计电子表格 - 方法一：哈希表
// 【题目描述】
// 电子表格是一个网格，它有 26 列（从 'A' 到 'Z'）和指定数量的 rows。每个单元格可以存储一个 0 到 10^5 之间的整数值。
//
// 请你实现一个 Spreadsheet 类：
//
// - Spreadsheet(int rows) 初始化一个具有 26 列（从 'A' 到 'Z'）和指定行数的电子表格。所有单元格最初的值都为 0 。
//
// - void setCell(String cell, int value) 设置指定单元格的值。单元格引用以 "AX" 的格式提供（例如，"A1"，"B10"），其中字母表示列（从 'A' 到 'Z'），数字表示从 1 开始的行号。
//
// - void resetCell(String cell) 重置指定单元格的值为 0 。
//
// - int getValue(String formula) 计算一个公式的值，格式为 "=X+Y"，其中 X 和 Y 要么 是单元格引用，要么非负整数，返回计算的和。
//
// 注意： 如果 getValue 引用一个未通过 setCell 明确设置的单元格，则该单元格的值默认为 0 。
//
// 示例 1：
//
// 输入：
//
// ["Spreadsheet", "getValue", "setCell", "getValue", "setCell", "getValue", "resetCell", "getValue"]
//
// [[3], ["=5+7"], ["A1", 10], ["=A1+6"], ["B2", 15], ["=A1+B2"], ["A1"], ["=A1+B2"]]
//
// 输出：
//
// [null, 12, null, 16, null, 25, null, 15]
//
// 解释
//
// Spreadsheet spreadsheet = new Spreadsheet(3); // 初始化一个具有 3 行和 26 列的电子表格
// spreadsheet.getValue("=5+7"); // 返回 12 (5+7)
// spreadsheet.setCell("A1", 10); // 设置 A1 为 10
// spreadsheet.getValue("=A1+6"); // 返回 16 (10+6)
// spreadsheet.setCell("B2", 15); // 设置 B2 为 15
// spreadsheet.getValue("=A1+B2"); // 返回 25 (10+15)
// spreadsheet.resetCell("A1"); // 重置 A1 为 0
// spreadsheet.getValue("=A1+B2"); // 返回 15 (0+15)
//
// 提示：
//
// - 1 <= rows <= 10^3
//
// - 0 <= value <= 10^5
//
// - 公式保证采用 "=X+Y" 格式，其中 X 和 Y 要么是有效的单元格引用，要么是小于等于 10^5 的 非负 整数。
//
// - 每个单元格引用由一个大写字母 'A' 到 'Z' 和一个介于 1 和 rows 之间的行号组成。
//
// - 总共 最多会对 setCell、resetCell 和 getValue 调用 10^4 次。
//
// 【算法思路】
// 电子表格行数可能很大但操作次数有限，且未设置单元格默认值为 0，因此无需分配完整二维网格，直接使用哈希表 d 仅存储非零/已设置的单元格。
// setCell 直接写入 d[cell] = value；resetCell 直接从哈希表中删除对应键即可恢复默认值 0。
// getValue 去掉首字符 「=」 后按 「+」 拆分出两个操作数：若首字符为数字则解析为整数，否则从哈希表中查询（不存在则返回 0），累加返回结果。
// 【图示推演】
// 以示例操作序列为例：
//   setCell(「A1」, 10)  -> d = {「A1」: 10}
//   getValue(「=A1+6」)  -> 拆分 「A1」(查表=10) + 「6」(整数=6) -> 返回 16
//   setCell(「B2」, 15)  -> d = {「A1」: 10, 「B2」: 15}
//   resetCell(「A1」)    -> d = {「B2」: 15}
//   getValue(「=A1+B2」) -> 拆分 「A1」(缺省=0) + 「B2」(查表=15) -> 返回 15。
// 【复杂度分析】
// 时间复杂度：setCell 与 resetCell 为 O(1)，getValue 为 O(L)，其中 L 为公式字符串长度。
// 空间复杂度：O(Q)，其中 Q 为 setCell 的调用次数，哈希表仅存储被设置过的单元格。
// ============================================================================
// clang-format on

class Spreadsheet {
private:
    unordered_map<string, int> d;

public:
    Spreadsheet(int rows) {}

    void setCell(string cell, int value) {
        // 直接更新哈希表中对应单元格的值
        d[cell] = value;
    }

    void resetCell(string cell) {
        // 删除键以将单元格重置为默认值 0
        d.erase(cell);
    }

    int getValue(string formula) {
        int ans = 0;
        stringstream ss(formula.substr(1));
        string cell;
        // 跳过开头的 「=」 并按 「+」 拆分操作数，区分数字常量与单元格引用求和
        while (getline(ss, cell, '+')) {
            if (isdigit(cell[0])) {
                ans += stoi(cell);
            } else {
                ans += d.count(cell) ? d[cell] : 0;
            }
        }
        return ans;
    }
};

/**
 * Your Spreadsheet object will be instantiated and called as such:
 * Spreadsheet* obj = new Spreadsheet(rows);
 * obj->setCell(cell,value);
 * obj->resetCell(cell);
 * int param_3 = obj->getValue(formula);
 */

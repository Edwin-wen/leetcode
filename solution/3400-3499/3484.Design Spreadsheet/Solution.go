// ============================================================================
// 3484. 设计电子表格 - 方法一：哈希表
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

type Spreadsheet struct {
    d map[string]int
}

func Constructor(rows int) Spreadsheet {
    return Spreadsheet{d: make(map[string]int)}
}

func (this *Spreadsheet) SetCell(cell string, value int) {
    // 在哈希表中设置单元格的值
    this.d[cell] = value
}

func (this *Spreadsheet) ResetCell(cell string) {
    // 从哈希表删除该单元格以重置为 0
    delete(this.d, cell)
}

func (this *Spreadsheet) GetValue(formula string) int {
    ans := 0
    cells := strings.Split(formula[1:], "+")
    for _, cell := range cells {
        // 尝试将拆分项解析为整数，失败则按单元格引用查表（Go map 缺省即为 0）
        if val, err := strconv.Atoi(cell); err == nil {
            ans += val
        } else {
            ans += this.d[cell]
        }
    }
    return ans
}


/**
 * Your Spreadsheet object will be instantiated and called as such:
 * obj := Constructor(rows);
 * obj.SetCell(cell,value);
 * obj.ResetCell(cell);
 * param_3 := obj.GetValue(formula);
 */

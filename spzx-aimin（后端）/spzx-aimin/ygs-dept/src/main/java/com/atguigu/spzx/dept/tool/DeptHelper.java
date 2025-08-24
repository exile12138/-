package com.atguigu.spzx.dept.tool;

import com.atguigu.spzx.model.entity.system.SysDept;
import com.atguigu.spzx.model.entity.system.SysMenu;

import java.util.ArrayList;
import java.util.List;

public class DeptHelper {
    /**
     * 使用递归方法建菜单
     * @param sysDeptList
     * @return
     */
    public static List<SysDept> buildTree(List<SysDept> sysDeptList) {
        List<SysDept> trees = new ArrayList<>();
        for (SysDept sysDept : sysDeptList) {
            if (sysDept.getParentId().longValue() == 0) {
                trees.add(findChildren(sysDept,sysDeptList));
            }
        }
        return trees;
    }

    /**
     * 递归查找子节点
     * @param treeNodes
     * @return
     */
    public static SysDept findChildren(SysDept sysDept, List<SysDept> treeNodes) {
        sysDept.setChildren(new ArrayList<SysDept>());
        for (SysDept it : treeNodes) {
            if(sysDept.getId().longValue() == it.getParentId().longValue()) {
                sysDept.getChildren().add(findChildren(it,treeNodes));
            }
        }
        return sysDept;
    }
}

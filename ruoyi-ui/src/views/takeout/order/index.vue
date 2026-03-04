<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单编号" prop="orderSn">
        <el-input
          v-model="queryParams.orderSn"
          placeholder="请输入订单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="订单状态" clearable>
          <el-option label="待支付" value="0" />
          <el-option label="已支付" value="1" />
          <el-option label="制作中" value="2" />
          <el-option label="配送中" value="3" />
          <el-option label="已送达" value="4" />
          <el-option label="已取消" value="5" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="orderList">
      <el-table-column label="ID" align="center" prop="id" />
      <el-table-column label="订单编号" align="center" prop="orderSn" />
      <el-table-column label="商家ID" align="center" prop="merchantId" />
      <el-table-column label="总金额" align="center" prop="totalAmount" />
      <el-table-column label="实付金额" align="center" prop="payAmount" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="warning">待支付</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="success">已支付</el-tag>
          <el-tag v-else-if="scope.row.status === '2'" type="primary">制作中</el-tag>
          <el-tag v-else-if="scope.row.status === '3'" type="primary">配送中</el-tag>
          <el-tag v-else-if="scope.row.status === '4'" type="success">已送达</el-tag>
          <el-tag v-else-if="scope.row.status === '5'" type="info">已取消</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
          >详情</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 订单详情对话框 -->
    <el-dialog title="订单详情" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" label-width="100px" size="mini">
        <el-row>
          <el-col :span="12">
            <el-form-item label="订单编号：">{{ form.orderSn }}</el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单状态：">
              <span v-if="form.status === '0'">待支付</span>
              <span v-else-if="form.status === '1'">已支付</span>
              <span v-else-if="form.status === '2'">制作中</span>
              <span v-else-if="form.status === '3'">配送中</span>
              <span v-else-if="form.status === '4'">已送达</span>
              <span v-else-if="form.status === '5'">已取消</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="收货地址：">{{ form.deliveryAddress }}</el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实付金额：">{{ form.payAmount }} 元</el-form-item>
          </el-col>
        </el-row>
        
        <el-divider content-position="center">商品明细</el-divider>
        <el-table :data="form.orderItemList" size="mini">
          <el-table-column label="菜品名称" prop="dishName" />
          <el-table-column label="单价" prop="price" />
          <el-table-column label="数量" prop="quantity" />
          <el-table-column label="小计">
            <template slot-scope="scope">
              {{ scope.row.price * scope.row.quantity }}
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listOrder, getOrder } from "@/api/takeout/order";

export default {
  name: "Order",
  data() {
    return {
      loading: true,
      showSearch: true,
      total: 0,
      orderList: [],
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderSn: null,
        status: null,
      },
      form: {
        orderItemList: []
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleView(row) {
      getOrder(row.id).then(response => {
        this.form = response.data;
        this.open = true;
      });
    },
  }
};
</script>

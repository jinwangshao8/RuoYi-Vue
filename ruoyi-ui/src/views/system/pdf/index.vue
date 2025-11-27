<template>
  <div class="app-container">
    <!-- 搜索表单 -->
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="PDF标题" prop="pdfTitle">
        <el-input
          v-model="queryParams.pdfTitle"
          placeholder="请输入PDF标题"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 240px"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="请选择状态"
          clearable
          style="width: 140px"
        >
          <el-option label="待处理" value="0" />
          <el-option label="处理中" value="1" />
          <el-option label="处理完成" value="2" />
          <el-option label="处理失败" value="3" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 工具栏 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:pdf:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:pdf:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:pdf:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:pdf:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 表格 -->
    <el-table
      v-loading="loading"
      :data="pdfList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="PDF标题" align="center" prop="pdfTitle" width="200" />
      <el-table-column label="PDF文件名" align="center" prop="pdfFileName" width="200" />
      <el-table-column label="文件大小" align="center" prop="pdfFileSize" width="100">
        <template slot-scope="scope">
          {{ formatFileSize(scope.row.pdfFileSize) }}
        </template>
      </el-table-column>
      <el-table-column label="总页数" align="center" prop="totalPages" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <el-tag :type="statusFormat(scope.row.status).type" size="small">
            {{ statusFormat(scope.row.status).label }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
            v-hasPermi="['system:pdf:query']"
          >查看图片</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:pdf:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:pdf:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 上传PDF对话框 -->
    <el-dialog
      :title="uploadTitle"
      :visible.sync="uploadDialogVisible"
      width="500px"
      append-to-body
    >
      <el-form ref="uploadForm" :model="uploadForm" label-width="80px">
        <el-form-item label="PDF标题" prop="pdfTitle" required>
          <el-input v-model="uploadForm.pdfTitle" placeholder="请输入PDF标题" />
        </el-form-item>
        <el-form-item label="PDF描述" prop="pdfDescription">
          <el-input v-model="uploadForm.pdfDescription" type="textarea" placeholder="请输入PDF描述" :rows="3" />
        </el-form-item>
        <el-form-item label="PDF文件" prop="file" required>
          <el-upload
            ref="upload"
            :limit="1"
            accept=".pdf"
            :headers="headers"
            :action="uploadUrl"
            :data="uploadForm"
            :file-list="fileList"
            :on-preview="handlePreview"
            :on-remove="handleRemove"
            :before-upload="beforeUpload"
            :on-success="handleUploadSuccess"
            :auto-upload="false"
            drag
          >
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">
              只能上传PDF文件，且不超过100MB
            </div>
          </el-upload>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitUpload">上传</el-button>
        <el-button @click="uploadDialogVisible = false">取消</el-button>
      </div>
    </el-dialog>

    <!-- 图片查看对话框 -->
    <el-dialog
      :title="'PDF图片查看 - ' + viewPdfTitle"
      :visible.sync="imageDialogVisible"
      width="90%"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-carousel
        v-if="imageList.length > 0"
        :interval="0"
        arrow="always"
        height="600px"
      >
        <el-carousel-item v-for="(image, index) in imageList" :key="image.imageId">
          <div class="image-container">
            <img :src="getImageUrl(image.imageFilePath)" :alt="'第' + image.pageNumber + '页'" />
            <div class="image-info">
              第{{ image.pageNumber }}页 / 共{{ imageList.length }}页
            </div>
          </div>
        </el-carousel-item>
      </el-carousel>
      <div v-else class="no-image">暂无图片</div>
    </el-dialog>
  </div>
</template>

<script>
import { listPdf, getPdf, delPdf, addPdf, updatePdf, getImages } from "@/api/system/pdf";
import { getToken } from "@/utils/auth";

export default {
  name: "Pdf",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // PDF列表
      pdfList: [],
      // 图片列表
      imageList: [],
      // 总条数
      total: 0,
      // 弹出层标题
      uploadTitle: "上传PDF",
      // 上传对话框参数
      uploadDialogVisible: false,
      // 图片查看对话框参数
      imageDialogVisible: false,
      // 查看PDF标题
      viewPdfTitle: "",
      // 上传表单参数
      uploadForm: {
        pdfTitle: "",
        pdfDescription: ""
      },
      // 文件列表
      fileList: [],
      // 上传地址
      uploadUrl: process.env.VUE_APP_BASE_API + "/system/pdf/upload",
      // 请求头
      headers: {
        Authorization: "Bearer " + getToken()
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        pdfTitle: undefined,
        status: undefined
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询PDF列表 */
    getList() {
      this.loading = true;
      listPdf(this.queryParams).then(response => {
        this.pdfList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 状态格式化
    statusFormat(status) {
      const statusMap = {
        0: { label: "待处理", type: "info" },
        1: { label: "处理中", type: "warning" },
        2: { label: "处理完成", type: "success" },
        3: { label: "处理失败", type: "danger" }
      };
      return statusMap[status] || { label: "未知", type: "info" };
    },
    // 文件大小格式化
    formatFileSize(size) {
      if (size == null || size === 0) {
        return "0 Bytes";
      }
      const k = 1024;
      const sizes = ["Bytes", "KB", "MB", "GB", "TB"];
      const i = Math.floor(Math.log(size) / Math.log(k));
      return parseFloat((size / Math.pow(k, i)).toFixed(2)) + " " + sizes[i];
    },
    /** 选中行数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.pdfId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 上传按钮操作 */
    handleAdd() {
      this.uploadTitle = "上传PDF";
      this.uploadDialogVisible = true;
      this.resetForm("uploadForm");
      this.fileList = [];
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.$modal.showModalForm({
        title: "修改PDF",
        formData: row,
        submit: (data) => {
          return updatePdf(data);
        },
        callback: () => {
          this.getList();
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const pdfIds = row.pdfId || this.ids;
      this.$modal.confirm(
        `<font color="#f56c6c">确认要删除PDF编号为"${pdfIds}"的数据项吗？</font>`
      ).then(function() {
        return delPdf(pdfIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download("/system/pdf/export", {
        ...this.queryParams
      }, `pdf_${new Date().getTime()}.xlsx`);
    },
    /** 查看图片 */
    handleView(row) {
      this.viewPdfTitle = row.pdfTitle;
      this.imageDialogVisible = true;
      getImages(row.pdfId).then(response => {
        this.imageList = response.data;
      });
    },
    /** 文件上传前处理 */
    beforeUpload(file) {
      const isPDF = file.type === "application/pdf";
      const isLt100M = file.size / 1024 / 1024 < 100;

      if (!isPDF) {
        this.$modal.msgError("上传文件只能是PDF格式!");
      }
      if (!isLt100M) {
        this.$modal.msgError("上传文件大小不能超过 100MB!");
      }
      return isPDF && isLt100M;
    },
    /** 文件上传成功处理 */
    handleUploadSuccess(response) {
      if (response.code === 200) {
        this.$modal.msgSuccess("PDF上传成功");
        this.uploadDialogVisible = false;
        this.fileList = [];
        this.getList();
      } else {
        this.$modal.msgError(response.msg);
      }
    },
    /** 文件预览处理 */
    handlePreview(file) {
      window.open(file.url);
    },
    /** 文件删除处理 */
    handleRemove(file) {
      const fileList = this.$refs.upload.fileList;
      this.$refs.upload.fileList.splice(fileList.indexOf(file), 1);
    },
    /** 提交上传 */
    submitUpload() {
      this.$refs.upload.submit();
    },
    /** 获取图片URL */
    getImageUrl(imageFilePath) {
      return process.env.VUE_APP_BASE_API + "/common/download?fileName=" + encodeURIComponent(imageFilePath) + "&delete=false";
    }
  }
};
</script>

<style scoped>
.image-container {
  position: relative;
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f5f5;
}

.image-container img {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
}

.image-info {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  background-color: rgba(0, 0, 0, 0.5);
  color: white;
  padding: 5px 10px;
  border-radius: 3px;
  font-size: 14px;
}

.no-image {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 600px;
  font-size: 18px;
  color: #909399;
}
</style>

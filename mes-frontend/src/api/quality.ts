import request from '@/utils/request'

export interface QualityInspection {
  id?: number
  inspectionNo?: string
  inspectionName: string
  inspectionType: string
  relatedOrderNo?: string
  relatedBatchNo?: string
  materialCode?: string
  materialName?: string
  inspectionStandard?: string
  inspectionMethod?: string
  inspectionItems?: string
  inspectionDate?: string
  inspectionPerson?: string
  inspectionResult?: string
  qualifiedCount?: number
  unqualifiedCount?: number
  handlingMeasures?: string
  remark?: string
  status?: string
  createTime?: string
}

export interface QualityRecord {
  id?: number
  recordNo?: string
  inspectionNo?: string
  inspectionName?: string
  relatedOrderNo?: string
  relatedBatchNo?: string
  materialCode?: string
  materialName?: string
  inspectionItem: string
  inspectionStandard?: string
  actualValue?: string
  unit?: string
  inspectionResult?: string
  qualifiedStatus?: string
  unqualifiedReason?: string
  handlingMeasures?: string
  responsiblePerson?: string
  recordDate?: string
  remark?: string
}

export interface PageParams {
  pageNum?: number
  pageSize?: number
}

export interface QualityInspectionParams extends PageParams {
  inspectionNo?: string
  inspectionName?: string
  inspectionType?: string
  inspectionResult?: string
  status?: string
  relatedOrderNo?: string
  materialCode?: string
}

export interface QualityRecordParams extends PageParams {
  recordNo?: string
  inspectionNo?: string
  inspectionName?: string
  qualifiedStatus?: string
  inspectionResult?: string
  relatedOrderNo?: string
  materialCode?: string
}

export const getInspectionList = (params: QualityInspectionParams) => {
  return request({
    url: '/api/mes/quality/inspection/list',
    method: 'get',
    params
  })
}

export const getInspectionById = (id: number) => {
  return request({
    url: `/api/mes/quality/inspection/${id}`,
    method: 'get'
  })
}

export const getInspectionByNo = (inspectionNo: string) => {
  return request({
    url: `/api/mes/quality/inspection/no/${inspectionNo}`,
    method: 'get'
  })
}

export const createInspection = (data: QualityInspection) => {
  return request({
    url: '/api/mes/quality/inspection',
    method: 'post',
    data
  })
}

export const updateInspection = (data: QualityInspection) => {
  return request({
    url: '/api/mes/quality/inspection',
    method: 'put',
    data
  })
}

export const deleteInspection = (id: number) => {
  return request({
    url: `/api/mes/quality/inspection/${id}`,
    method: 'delete'
  })
}

export const getInspectionStatistics = () => {
  return request({
    url: '/api/mes/quality/inspection/statistics',
    method: 'get'
  })
}

export const getInspectionsByOrderNo = (orderNo: string) => {
  return request({
    url: `/api/mes/quality/inspection/order/${orderNo}`,
    method: 'get'
  })
}

export const getInspectionsByMaterialCode = (materialCode: string) => {
  return request({
    url: `/api/mes/quality/inspection/material/${materialCode}`,
    method: 'get'
  })
}

export const getRecordList = (params: QualityRecordParams) => {
  return request({
    url: '/api/mes/quality/record/list',
    method: 'get',
    params
  })
}

export const getRecordById = (id: number) => {
  return request({
    url: `/api/mes/quality/record/${id}`,
    method: 'get'
  })
}

export const getRecordByNo = (recordNo: string) => {
  return request({
    url: `/api/mes/quality/record/no/${recordNo}`,
    method: 'get'
  })
}

export const createRecord = (data: QualityRecord) => {
  return request({
    url: '/api/mes/quality/record',
    method: 'post',
    data
  })
}

export const updateRecord = (data: QualityRecord) => {
  return request({
    url: '/api/mes/quality/record',
    method: 'put',
    data
  })
}

export const deleteRecord = (id: number) => {
  return request({
    url: `/api/mes/quality/record/${id}`,
    method: 'delete'
  })
}

export const getRecordStatistics = () => {
  return request({
    url: '/api/mes/quality/record/statistics',
    method: 'get'
  })
}

export const getRecordsByInspectionNo = (inspectionNo: string) => {
  return request({
    url: `/api/mes/quality/record/inspection/${inspectionNo}`,
    method: 'get'
  })
}

export const getRecordsByOrderNo = (orderNo: string) => {
  return request({
    url: `/api/mes/quality/record/order/${orderNo}`,
    method: 'get'
  })
}

export const getRecordsByMaterialCode = (materialCode: string) => {
  return request({
    url: `/api/mes/quality/record/material/${materialCode}`,
    method: 'get'
  })
}

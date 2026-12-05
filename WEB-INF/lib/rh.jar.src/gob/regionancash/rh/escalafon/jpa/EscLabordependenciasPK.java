/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Embeddable;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ 
/*     */ @Embeddable
/*     */ public class EscLabordependenciasPK
/*     */   implements Serializable
/*     */ {
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_percl")
/*     */   private int idPercl;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "labor")
/*     */   private String labor;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_dep")
/*     */   private int idDep;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "fec_ini")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecIni;
/*     */   
/*     */   public EscLabordependenciasPK() {}
/*     */   
/*     */   public EscLabordependenciasPK(int idPercl, String labor, int idDep, Date fecIni) {
/*  32 */     this.idPercl = idPercl;
/*  33 */     this.labor = labor;
/*  34 */     this.idDep = idDep;
/*  35 */     this.fecIni = fecIni;
/*     */   }
/*     */   
/*     */   public int getIdPercl() {
/*  39 */     return this.idPercl;
/*     */   }
/*     */   
/*     */   public void setIdPercl(int idPercl) {
/*  43 */     this.idPercl = idPercl;
/*     */   }
/*     */   
/*     */   public String getLabor() {
/*  47 */     return this.labor;
/*     */   }
/*     */   
/*     */   public void setLabor(String labor) {
/*  51 */     this.labor = labor;
/*     */   }
/*     */   
/*     */   public int getIdDep() {
/*  55 */     return this.idDep;
/*     */   }
/*     */   
/*     */   public void setIdDep(int idDep) {
/*  59 */     this.idDep = idDep;
/*     */   }
/*     */   
/*     */   public Date getFecIni() {
/*  63 */     return this.fecIni;
/*     */   }
/*     */   
/*     */   public void setFecIni(Date fecIni) {
/*  67 */     this.fecIni = fecIni;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  72 */     int hash = 0;
/*  73 */     hash += this.idPercl;
/*  74 */     hash += (this.labor != null) ? this.labor.hashCode() : 0;
/*  75 */     hash += this.idDep;
/*  76 */     hash += (this.fecIni != null) ? this.fecIni.hashCode() : 0;
/*  77 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  83 */     if (!(object instanceof EscLabordependenciasPK)) {
/*  84 */       return false;
/*     */     }
/*  86 */     EscLabordependenciasPK other = (EscLabordependenciasPK)object;
/*  87 */     if (this.idPercl != other.idPercl) {
/*  88 */       return false;
/*     */     }
/*  90 */     if ((this.labor == null && other.labor != null) || (this.labor != null && !this.labor.equals(other.labor))) {
/*  91 */       return false;
/*     */     }
/*  93 */     if (this.idDep != other.idDep) {
/*  94 */       return false;
/*     */     }
/*  96 */     if ((this.fecIni == null && other.fecIni != null) || (this.fecIni != null && !this.fecIni.equals(other.fecIni))) {
/*  97 */       return false;
/*     */     }
/*  99 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 104 */     return "org.jsuns.escalafon.jpa.EscLabordependenciasPK[ idPercl=" + this.idPercl + ", labor=" + this.labor + ", idDep=" + this.idDep + ", fecIni=" + this.fecIni + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscLabordependenciasPK.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
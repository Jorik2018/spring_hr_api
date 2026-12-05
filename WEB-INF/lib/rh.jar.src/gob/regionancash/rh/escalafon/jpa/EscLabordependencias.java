/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.EmbeddedId;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_labordependencias")
/*     */ @XmlRootElement
/*     */ public class EscLabordependencias
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @EmbeddedId
/*     */   protected EscLabordependenciasPK escLabordependenciasPK;
/*     */   @Column(name = "fec_fin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecFin;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "activo")
/*     */   private boolean activo;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "jefe")
/*     */   private boolean jefe;
/*     */   @Column(name = "cod_dtra")
/*     */   private String codDtra;
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "migrado")
/*     */   private boolean migrado;
/*     */   @JoinColumn(name = "id_percl", referencedColumnName = "id_percl", insertable = false, updatable = false)
/*     */   @ManyToOne(optional = false)
/*     */   private EscCarreraLaboral escCarreraLaboral;
/*     */   
/*     */   public EscLabordependencias() {}
/*     */   
/*     */   public EscLabordependencias(EscLabordependenciasPK escLabordependenciasPK) {
/*  48 */     this.escLabordependenciasPK = escLabordependenciasPK;
/*     */   }
/*     */   
/*     */   public EscLabordependencias(EscLabordependenciasPK escLabordependenciasPK, boolean activo, boolean jefe, boolean migrado) {
/*  52 */     this.escLabordependenciasPK = escLabordependenciasPK;
/*  53 */     this.activo = activo;
/*  54 */     this.jefe = jefe;
/*  55 */     this.migrado = migrado;
/*     */   }
/*     */   
/*     */   public EscLabordependencias(int idPercl, String labor, int idDep, Date fecIni) {
/*  59 */     this.escLabordependenciasPK = new EscLabordependenciasPK(idPercl, labor, idDep, fecIni);
/*     */   }
/*     */   
/*     */   public EscLabordependenciasPK getEscLabordependenciasPK() {
/*  63 */     return this.escLabordependenciasPK;
/*     */   }
/*     */   
/*     */   public void setEscLabordependenciasPK(EscLabordependenciasPK escLabordependenciasPK) {
/*  67 */     this.escLabordependenciasPK = escLabordependenciasPK;
/*     */   }
/*     */   
/*     */   public Date getFecFin() {
/*  71 */     return this.fecFin;
/*     */   }
/*     */   
/*     */   public void setFecFin(Date fecFin) {
/*  75 */     this.fecFin = fecFin;
/*     */   }
/*     */   
/*     */   public boolean getActivo() {
/*  79 */     return this.activo;
/*     */   }
/*     */   
/*     */   public void setActivo(boolean activo) {
/*  83 */     this.activo = activo;
/*     */   }
/*     */   
/*     */   public boolean getJefe() {
/*  87 */     return this.jefe;
/*     */   }
/*     */   
/*     */   public void setJefe(boolean jefe) {
/*  91 */     this.jefe = jefe;
/*     */   }
/*     */   
/*     */   public String getCodDtra() {
/*  95 */     return this.codDtra;
/*     */   }
/*     */   
/*     */   public void setCodDtra(String codDtra) {
/*  99 */     this.codDtra = codDtra;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/* 103 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 107 */     this.descripcion = descripcion;
/*     */   }
/*     */   
/*     */   public boolean getMigrado() {
/* 111 */     return this.migrado;
/*     */   }
/*     */   
/*     */   public void setMigrado(boolean migrado) {
/* 115 */     this.migrado = migrado;
/*     */   }
/*     */   
/*     */   public EscCarreraLaboral getEscCarreraLaboral() {
/* 119 */     return this.escCarreraLaboral;
/*     */   }
/*     */   
/*     */   public void setEscCarreraLaboral(EscCarreraLaboral escCarreraLaboral) {
/* 123 */     this.escCarreraLaboral = escCarreraLaboral;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 128 */     int hash = 0;
/* 129 */     hash += (this.escLabordependenciasPK != null) ? this.escLabordependenciasPK.hashCode() : 0;
/* 130 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 136 */     if (!(object instanceof EscLabordependencias)) {
/* 137 */       return false;
/*     */     }
/* 139 */     EscLabordependencias other = (EscLabordependencias)object;
/* 140 */     if ((this.escLabordependenciasPK == null && other.escLabordependenciasPK != null) || (this.escLabordependenciasPK != null && !this.escLabordependenciasPK.equals(other.escLabordependenciasPK))) {
/* 141 */       return false;
/*     */     }
/* 143 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 148 */     return "org.jsuns.escalafon.jpa.EscLabordependencias[ escLabordependenciasPK=" + this.escLabordependenciasPK + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscLabordependencias.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
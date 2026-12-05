/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.Table;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_categoria")
/*     */ public class EscCategoria
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_categoria")
/*     */   private Short idCategoria;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "categoria")
/*     */   private String categoria;
/*     */   @Column(name = "dedicacion")
/*     */   private String dedicacion;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "abrev_cat")
/*     */   private String abrevCat;
/*     */   @Column(name = "abrev_ded")
/*     */   private String abrevDed;
/*     */   @JoinColumn(name = "id_cat", referencedColumnName = "id_cat")
/*     */   @ManyToOne
/*     */   private EscCategoriaDoc idCat;
/*     */   
/*     */   public EscCategoria() {}
/*     */   
/*     */   public EscCategoria(Short idCategoria) {
/*  39 */     this.idCategoria = idCategoria;
/*     */   }
/*     */   
/*     */   public EscCategoria(Short idCategoria, String categoria, String abrevCat) {
/*  43 */     this.idCategoria = idCategoria;
/*  44 */     this.categoria = categoria;
/*  45 */     this.abrevCat = abrevCat;
/*     */   }
/*     */   
/*     */   public Short getIdCategoria() {
/*  49 */     return this.idCategoria;
/*     */   }
/*     */   
/*     */   public void setIdCategoria(Short idCategoria) {
/*  53 */     this.idCategoria = idCategoria;
/*     */   }
/*     */   
/*     */   public String getCategoria() {
/*  57 */     return this.categoria;
/*     */   }
/*     */   
/*     */   public void setCategoria(String categoria) {
/*  61 */     this.categoria = categoria;
/*     */   }
/*     */   
/*     */   public String getDedicacion() {
/*  65 */     return this.dedicacion;
/*     */   }
/*     */   
/*     */   public void setDedicacion(String dedicacion) {
/*  69 */     this.dedicacion = dedicacion;
/*     */   }
/*     */   
/*     */   public String getAbrevCat() {
/*  73 */     return this.abrevCat;
/*     */   }
/*     */   
/*     */   public void setAbrevCat(String abrevCat) {
/*  77 */     this.abrevCat = abrevCat;
/*     */   }
/*     */   
/*     */   public String getAbrevDed() {
/*  81 */     return this.abrevDed;
/*     */   }
/*     */   
/*     */   public void setAbrevDed(String abrevDed) {
/*  85 */     this.abrevDed = abrevDed;
/*     */   }
/*     */ 
/*     */   
/*     */   public EscCategoriaDoc getIdCat() {
/*  90 */     return this.idCat;
/*     */   }
/*     */   
/*     */   public void setIdCat(EscCategoriaDoc idCat) {
/*  94 */     this.idCat = idCat;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  99 */     int hash = 0;
/* 100 */     hash += (this.idCategoria != null) ? this.idCategoria.hashCode() : 0;
/* 101 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 107 */     if (!(object instanceof EscCategoria)) {
/* 108 */       return false;
/*     */     }
/* 110 */     EscCategoria other = (EscCategoria)object;
/* 111 */     if ((this.idCategoria == null && other.idCategoria != null) || (this.idCategoria != null && !this.idCategoria.equals(other.idCategoria))) {
/* 112 */       return false;
/*     */     }
/* 114 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 119 */     return "org.jsuns.escalafon.jpa.EscCategoria[ idCategoria=" + this.idCategoria + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscCategoria.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
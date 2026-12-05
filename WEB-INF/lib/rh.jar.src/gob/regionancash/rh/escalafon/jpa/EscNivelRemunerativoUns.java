/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.EmbeddedId;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_nivel_remunerativo_uns")
/*     */ @XmlRootElement
/*     */ public class EscNivelRemunerativoUns
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @EmbeddedId
/*     */   protected EscNivelRemunerativoUnsPK escNivelRemunerativoUnsPK;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "nivel")
/*     */   private String nivel;
/*     */   @Column(name = "dedicacion")
/*     */   private String dedicacion;
/*     */   @Column(name = "abrev_cat")
/*     */   private String abrevCat;
/*     */   @Column(name = "abrev_ded")
/*     */   private String abrevDed;
/*     */   @JoinColumn(name = "id_cat", referencedColumnName = "id_cat")
/*     */   @ManyToOne
/*     */   private EscCategoriaDoc idCat;
/*     */   @JoinColumn(name = "id_go", referencedColumnName = "id_go")
/*     */   @ManyToOne(optional = false)
/*     */   private EscGrupoOcupacional idGo;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "escNivelRemunerativoUns")
/*     */   private List<EscCapUns> escCapUnsList;
/*     */   
/*     */   public EscNivelRemunerativoUns() {}
/*     */   
/*     */   public EscNivelRemunerativoUns(EscNivelRemunerativoUnsPK escNivelRemunerativoUnsPK) {
/*  47 */     this.escNivelRemunerativoUnsPK = escNivelRemunerativoUnsPK;
/*     */   }
/*     */   
/*     */   public EscNivelRemunerativoUns(EscNivelRemunerativoUnsPK escNivelRemunerativoUnsPK, String nivel) {
/*  51 */     this.escNivelRemunerativoUnsPK = escNivelRemunerativoUnsPK;
/*  52 */     this.nivel = nivel;
/*     */   }
/*     */   
/*     */   public EscNivelRemunerativoUns(short idNivel, boolean tipo) {
/*  56 */     this.escNivelRemunerativoUnsPK = new EscNivelRemunerativoUnsPK(idNivel, tipo);
/*     */   }
/*     */   
/*     */   public EscNivelRemunerativoUnsPK getEscNivelRemunerativoUnsPK() {
/*  60 */     return this.escNivelRemunerativoUnsPK;
/*     */   }
/*     */   
/*     */   public void setEscNivelRemunerativoUnsPK(EscNivelRemunerativoUnsPK escNivelRemunerativoUnsPK) {
/*  64 */     this.escNivelRemunerativoUnsPK = escNivelRemunerativoUnsPK;
/*     */   }
/*     */   
/*     */   public String getNivel() {
/*  68 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(String nivel) {
/*  72 */     this.nivel = nivel;
/*     */   }
/*     */   
/*     */   public String getDedicacion() {
/*  76 */     return this.dedicacion;
/*     */   }
/*     */   
/*     */   public void setDedicacion(String dedicacion) {
/*  80 */     this.dedicacion = dedicacion;
/*     */   }
/*     */   
/*     */   public String getAbrevCat() {
/*  84 */     return this.abrevCat;
/*     */   }
/*     */   
/*     */   public void setAbrevCat(String abrevCat) {
/*  88 */     this.abrevCat = abrevCat;
/*     */   }
/*     */   
/*     */   public String getAbrevDed() {
/*  92 */     return this.abrevDed;
/*     */   }
/*     */   
/*     */   public void setAbrevDed(String abrevDed) {
/*  96 */     this.abrevDed = abrevDed;
/*     */   }
/*     */   
/*     */   public EscCategoriaDoc getIdCat() {
/* 100 */     return this.idCat;
/*     */   }
/*     */   
/*     */   public void setIdCat(EscCategoriaDoc idCat) {
/* 104 */     this.idCat = idCat;
/*     */   }
/*     */   
/*     */   public EscGrupoOcupacional getIdGo() {
/* 108 */     return this.idGo;
/*     */   }
/*     */   
/*     */   public void setIdGo(EscGrupoOcupacional idGo) {
/* 112 */     this.idGo = idGo;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCapUns> getEscCapUnsList() {
/* 117 */     return this.escCapUnsList;
/*     */   }
/*     */   
/*     */   public void setEscCapUnsList(List<EscCapUns> escCapUnsList) {
/* 121 */     this.escCapUnsList = escCapUnsList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 126 */     int hash = 0;
/* 127 */     hash += (this.escNivelRemunerativoUnsPK != null) ? this.escNivelRemunerativoUnsPK.hashCode() : 0;
/* 128 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 134 */     if (!(object instanceof EscNivelRemunerativoUns)) {
/* 135 */       return false;
/*     */     }
/* 137 */     EscNivelRemunerativoUns other = (EscNivelRemunerativoUns)object;
/* 138 */     if ((this.escNivelRemunerativoUnsPK == null && other.escNivelRemunerativoUnsPK != null) || (this.escNivelRemunerativoUnsPK != null && !this.escNivelRemunerativoUnsPK.equals(other.escNivelRemunerativoUnsPK))) {
/* 139 */       return false;
/*     */     }
/* 141 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 146 */     return "org.jsuns.escalafon.jpa.EscNivelRemunerativoUns[ escNivelRemunerativoUnsPK=" + this.escNivelRemunerativoUnsPK + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscNivelRemunerativoUns.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
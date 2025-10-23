package com.ivy.app.di

import com.ivy.app.Application

interface AppGraph {
  val application: Application
}

interface Platform {
  val name: String
}